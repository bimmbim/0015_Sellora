package com.bimabaraja.sellora.ui.produk

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.viewModelScope
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.repository.ProdukRepository
import com.bimabaraja.sellora.util.Resource
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ProdukUiState(
    val items: List<ProdukDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val searchQuery: String = "",
    val kategoriFilter: Int? = null,
    val form: ProdukFormState = ProdukFormState(),
    val message: String? = null
)

data class ProdukFormState(
    val id: Int? = null,
    val nama: String = "",
    val kategoriId: Int = 0,
    val harga: Int = 0,
    val stok: Int = 0,
    val deskripsi: String = "",
    val namaError: String? = null,
    val kategoriError: String? = null,
    val hargaError: String? = null,
    val stokError: String? = null,
    val deskripsiError: String? = null,
    val isSaving: Boolean = false
)

class ProdukViewModel(
    private val produkRepository: ProdukRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProdukUiState())
    val uiState: StateFlow<ProdukUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    initViewModelScope { init { fetchProduk() } }

    fun openCreateForm() {
        _uiState.update {
            it.copy(isFormVisible = true, form = ProdukFormState())
        }
    }

    fun openEditForm(produk: ProdukDto) {
        _uiState.update {
            it.copy(isFormVisible = true, form = ProdukFormState(
                id = produk.id,
                nama = produk.nama,
                kategoriId = produk.kategoriId,
                harga = produk.harga,
                stok = produk.stok,
                deskripsi = produk.deskripsi ?: ""
            ))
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

    fun onDeskripsiChange(deskripsi: String) {
        _uiState.update { it.copy(form = it.form.copy(deskripsi = deskripsi, deskripsiError = null)) }
    }

    fun onSave() {
        val form = _uiState.value.form
        when {
            form.nama.isBlank() -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama produk wajib diisi")) }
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
            val kategoriId = form.kategoriId
            val harga = form.harga
            val stok = form.stok
            val deskripsi = form.deskripsi.trim().ifEmpty { null }
            val foto = null // Foto akan diunggah setelah disimpan, path disesuaikan oleh server

            val result = if (form.id == null) {
                produkRepository.create(nama, kategoriId, harga, stok, deskripsi, null)
            } else {
                produkRepository.update(form.id, nama, kategoriId, harga, stok, deskripsi, null)
            }

            _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
            when (result) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isFormVisible = false, form = ProdukFormState(), message = if (form.id == null) "Produk berhasil ditambahkan" else "Produk berhasil diubah") }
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

    fun fetchProduk(search: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = produkRepository.getAll(search = search)
            when (result) {
                is Resource.Success -> _uiState.update { it.copy(
                    items = result.data?.items ?: emptyList(),
                    isLoading = false,
                    isEmpty = (result.data?.items?.isEmpty() ?: true)
                )}
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun fetchProdukByKategori(kategoriId: Int, search: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, kategoriFilter = kategoriId) }
            val result = produkRepository.getAll(search = search, kategoriId = kategoriId)
            when (result) {
                is Resource.Success -> _uiState.update { it.copy(
                    items = result.data?.items ?: emptyList(),
                    isLoading = false,
                    isEmpty = (result.data?.items?.isEmpty() ?: true)
                )}
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun deleteProduk(produk: ProdukDto) {
        viewModelScope.launch {
            when (val result = produkRepository.delete(produk.id)) {
                is Resource.Success -> _uiState.update { it.copy(
                    items = it.items.filterNot { it.id == produk.id },
                    message = "Produk berhasil dihapus"
                )}
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                ProdukViewModel(application.container.produkRepository)
            }
        }
    }
}