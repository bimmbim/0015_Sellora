package com.bimabaraja.sellora.ui.produk

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.repository.ProdukRepository
import com.bimabaraja.sellora.util.Resource
import android.content.Context
import android.net.Uri
import android.util.Log
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * State flow utama untuk UI ProdukScreen.
 * Menyaksikan seluruh state yang diperlukan untuk merender katalog dan form produk.
 */
data class ProdukUiState(
    /** Daftar produk yang ditampilkan di LazyColumn */
    val items: List<ProdukDto> = emptyList(),
    /** Indikator sedang memuat data dari server */
    val isLoading: Boolean = false,
    /** Pesan error dari server jika gagal memuat atau memproses data */
    val errorMessage: String? = null,
    /** Indikator jika tidak ada produk dalam katalog */
    val isEmpty: Boolean = false,
    /** Kata kunci pencarian yang digunakan untuk filter produk */
    val searchQuery: String = "",
    /** ID kategori yang sedang difilter (null jika semua kategori) */
    val kategoriFilter: Int? = null,
    /** Indikator jika form tambah/ubah produk sedang ditampilkan */
    val isFormVisible: Boolean = false,
    /** Form state yang berisi data produk yang diisi user */
    val form: ProdukFormState = ProdukFormState(),
    /** Pesan informasi untuk ditampilkan di UI (success, error, dll) */
    val message: String? = null
)

/**
 * State form untuk menambah atau mengubah data produk.
 * Berisi semua field validasi yang diperlukan oleh form ProdukForm.
 */
data class ProdukFormState(
    /** ID produk jika sedang diedit, null jika sedang ditambahkan baru */
    val id: Int? = null,
    /** Nama produk */
    val nama: String = "",
    /** ID kategori yang dipilih */
    val kategoriId: Int = 0,
    /** Harga produk dalam rupiah */
    val harga: Int = 0,
    /** Stok yang tersedia */
    val stok: Int = 0,
    /** Deskripsi produk (opsional) */
    val deskripsi: String = "",
    val photoUri: String? = null,
    val existingPhoto: String? = null,
    /** Error message jika nama produk kosong atau terlalu panjang */
    val namaError: String? = null,
    /** Error message jika kategori belum dipilih */
    val kategoriError: String? = null,
    /** Error message jika harga tidak valid (harus > 0) */
    val hargaError: String? = null,
    /** Error message jika stok negatif */
    val stokError: String? = null,
    /** Error message jika terjadi kesalahan pada server */
    val errorMessage: String? = null,
    /** Indikator jika proses save sedang berlangsung */
    val isSaving: Boolean = false
)

/**
 * ViewModel untuk halaman ProdukScreen.
 * Mengelola state produk, form CRUD, dan navigasi ke detail produk.
 * Mengikuti arsitektur MVVM dengan StateFlow untuk aliran data yang terpusat.
 */
class ProdukViewModel(
    private val produkRepository: ProdukRepository,
    private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProdukUiState())
    val uiState: StateFlow<ProdukUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        fetchProduk()
    }

/**
 * Menampilkan form tambah produk baru.
 * Mereset form state dan menampilkan dialog/Surface form.
 */
    fun openCreateForm() {
        _uiState.update { it.copy(isFormVisible = true, form = ProdukFormState()) }
    }

    fun openEditForm(produk: ProdukDto) {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = ProdukFormState(
                    id = produk.id,
                    nama = produk.nama,
                    kategoriId = produk.kategoriId,
                    harga = produk.harga,
                    stok = produk.stok,
                    deskripsi = produk.deskripsi ?: "",
                    existingPhoto = produk.foto
                )
            )
        }
    }

    fun closeForm() {
        _uiState.update { it.copy(isFormVisible = false, form = ProdukFormState()) }
    }

    fun onNamaChange(nama: String) {
        _uiState.update { it.copy(form = it.form.copy(nama = nama, namaError = null)) }
    }

    fun onKategoriChange(kategoriId: Int) {
        _uiState.update { it.copy(form = it.form.copy(kategoriId = kategoriId, kategoriError = null)) }
    }

    fun onHargaChange(harga: Int) {
        _uiState.update { it.copy(form = it.form.copy(harga = harga, hargaError = null)) }
    }

    fun onStokChange(stok: Int) {
        _uiState.update { it.copy(form = it.form.copy(stok = stok, stokError = null)) }
    }

    fun onPhotoSelected(uri: Uri) {
        Log.d("SELLORA_UPLOAD", "photo selected uri=$uri")
        _uiState.update { it.copy(form = it.form.copy(photoUri = uri.toString())) }
    }

    fun onDeskripsiChange(deskripsi: String) {
        _uiState.update { it.copy(form = it.form.copy(deskripsi = deskripsi)) }
    }

    fun onSave() {
        val form = _uiState.value.form
        when {
            form.nama.isBlank() -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama produk wajib diisi")) }
            form.nama.length > 100 -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama produk maksimal 100 karakter")) }
            form.kategoriId == 0 -> _uiState.update { it.copy(form = it.form.copy(kategoriError = "Kategori wajib dipilih")) }
            form.harga <= 0 -> _uiState.update { it.copy(form = it.form.copy(hargaError = "Harga harus lebih dari 0")) }
            form.stok < 0 -> _uiState.update { it.copy(form = it.form.copy(stokError = "Stok tidak boleh negatif")) }
            else -> saveProduk(form)
        }
    }

    private fun saveProduk(form: ProdukFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true, errorMessage = null)) }
        viewModelScope.launch {
            val nama = form.nama.trim()
            val deskripsi = form.deskripsi.trim().ifEmpty { null }
            val result = if (form.id == null) {
                produkRepository.create(nama, form.kategoriId, form.harga, form.stok, deskripsi, null)
            } else {
                produkRepository.update(form.id, nama, form.kategoriId, form.harga, form.stok, deskripsi, null)
            }
            _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
            when (result) {
                is Resource.Success -> {
                    val productId: Int? = form.id ?: result.data.toString().toIntOrNull()
                    Log.d("SELLORA_UPLOAD", "ViewModel productId=$productId formId=${form.id} create=${form.id == null} resultData=${result.data}")
                    val uploadError = form.photoUri?.let { uri ->
                        if (productId == null) Resource.Error("ID produk tidak ditemukan")
                        else produkRepository.uploadPhoto(productId, context, Uri.parse(uri))
                    }
                    if (uploadError is Resource.Error) {
                        _uiState.update { it.copy(form = it.form.copy(errorMessage = uploadError.message)) }
                        return@launch
                    }
                    _uiState.update {
                        it.copy(
                            isFormVisible = false,
                            form = ProdukFormState(),
                            message = if (form.id == null) "Produk berhasil ditambahkan" else "Produk berhasil diubah"
                        )
                    }
                    fetchProduk()
                }
                is Resource.Error -> _uiState.update { it.copy(form = it.form.copy(errorMessage = result.message)) }
                is Resource.Loading -> {}
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            fetchProduk(query)
        }
    }

/**
 * Memuat daftar produk dari server dengan filter opsional.
 * Menerima parameter search untuk pencarian dan kategoriFilter untuk filter kategori.
 * Menampilkan indikator loading saat data diproses.
 */
    fun fetchProduk(search: String? = _uiState.value.searchQuery) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = produkRepository.getAll(search = search, kategoriId = _uiState.value.kategoriFilter)
            when (result) {
                is Resource.Success -> {
                    val items = result.data?.items ?: emptyList()
                    _uiState.update { it.copy(items = items, isLoading = false, isEmpty = items.isEmpty()) }
                }
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun fetchProdukByKategori(kategoriId: Int, search: String? = _uiState.value.searchQuery) {
        _uiState.update { it.copy(kategoriFilter = kategoriId) }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = produkRepository.getAll(search = search, kategoriId = kategoriId)
            when (result) {
                is Resource.Success -> {
                    val items = result.data?.items ?: emptyList()
                    _uiState.update { it.copy(items = items, isLoading = false, isEmpty = items.isEmpty()) }
                }
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

/**
 * Menghapus produk dari server berdasarkan ID.
 * Menampilkan pesan sukses atau error sesuai respons dari server.
 * setelah penghapusan, daftar produk akan refreshed otomatis.
 */
    fun deleteProduk(produk: ProdukDto) {
        viewModelScope.launch {
            when (val result = produkRepository.delete(produk.id)) {
                is Resource.Success -> {
                    fetchProduk()
                    _uiState.update { state ->
                        val sisa = state.items.filterNot { it.id == produk.id }
                        state.copy(items = sisa, isEmpty = sisa.isEmpty(), message = "Produk berhasil dihapus")
                    }
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

/** Menghapus pesan informasi yang ditampilkan di UI. */
    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                ProdukViewModel(application.container.produkRepository, application.applicationContext)
            }
        }
    }
}