package com.bimabaraja.sellora.ui.pesanan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.PesananDto
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.data.repository.PesananRepository
import com.bimabaraja.sellora.data.repository.ProdukRepository
import com.bimabaraja.sellora.data.repository.SesiLiveRepository
import com.bimabaraja.sellora.util.Resource
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PesananUiState(
    val items: List<PesananDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val searchQuery: String = "",
    val sesiFilter: Int? = null,
    val statusPembayaranFilter: String? = null,
    val statusPesananFilter: String? = null,
    val isFormVisible: Boolean = false,
    val form: PesananFormState = PesananFormState(),
    val message: String? = null,
    // Data untuk dropdown pada form
    val sesiList: List<SesiLiveDto> = emptyList(),
    val produkList: List<ProdukDto> = emptyList()
)

data class PesananFormState(
    val id: Int? = null,
    val sesiLiveId: Int? = null,
    val produkId: Int? = null,
    val namaPembeli: String = "",
    val jumlah: Int = 1,
    val catatan: String = "",
    val statusPembayaran: String = "Belum Dibayar",
    val statusPesanan: String = "Baru",
    val namaError: String? = null,
    val jumlahError: String? = null,
    val errorMessage: String? = null,
    val produk: ProdukDto? = null,
    val isSaving: Boolean = false
) {
    val totalHarga: Int get() = (produk?.harga ?: 0) * jumlah
}

class PesananViewModel(
    private val pesananRepository: PesananRepository,
    private val sesiLiveRepository: SesiLiveRepository,
    private val produkRepository: ProdukRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PesananUiState())
    val uiState: StateFlow<PesananUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init { fetchPesanan() }

    fun openCreateForm() {
        _uiState.update {
            it.copy(isFormVisible = true, form = PesananFormState())
        }
        loadDropdownData()
    }

    fun openEditForm(pesanan: PesananDto) {
        val produk = _uiState.value.produkList.find { it.id == pesanan.produkId }
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = PesananFormState(
                    id = pesanan.id,
                    sesiLiveId = pesanan.sesiLiveId,
                    produkId = pesanan.produkId,
                    namaPembeli = pesanan.namaPembeli,
                    jumlah = pesanan.jumlah,
                    catatan = pesanan.catatan ?: "",
                    statusPembayaran = pesanan.statusPembayaran,
                    statusPesanan = pesanan.statusPesanan,
                    produk = produk
                )
            )
        }
        loadDropdownData()
    }

    /** Memuat daftar sesi live dan produk untuk pilihan pada form pesanan. */
    private fun loadDropdownData() {
        viewModelScope.launch {
            when (val sesiResult = sesiLiveRepository.getAll()) {
                is Resource.Success -> _uiState.update { it.copy(sesiList = sesiResult.data) }
                else -> {}
            }
            when (val produkResult = produkRepository.getAll(limit = 100)) {
                is Resource.Success -> _uiState.update { it.copy(produkList = produkResult.data.items) }
                else -> {}
            }
        }
    }

    fun closeForm() {
        _uiState.update { it.copy(isFormVisible = false, form = PesananFormState()) }
    }

    fun onSesiLiveChange(sesiLiveId: Int) {
        _uiState.update { it.copy(form = it.form.copy(sesiLiveId = sesiLiveId, errorMessage = null)) }
    }

    fun onProdukChange(produkId: Int) {
        val produk = _uiState.value.produkList.find { it.id == produkId }
        _uiState.update { it.copy(form = it.form.copy(produkId = produkId, produk = produk, errorMessage = null)) }
    }

    fun onNamaPembeliChange(nama: String) {
        _uiState.update { it.copy(form = it.form.copy(namaPembeli = nama, namaError = null, errorMessage = null)) }
    }

    fun onJumlahChange(jumlah: Int) {
        _uiState.update { it.copy(form = it.form.copy(jumlah = jumlah, jumlahError = null, errorMessage = null)) }
    }

    fun onCatatanChange(catatan: String) {
        _uiState.update { it.copy(form = it.form.copy(catatan = catatan, errorMessage = null)) }
    }

    fun onStatusPembayaranChange(status: String) {
        _uiState.update { it.copy(form = it.form.copy(statusPembayaran = status)) }
    }

    fun onStatusPesananChange(status: String) {
        _uiState.update { it.copy(form = it.form.copy(statusPesanan = status)) }
    }

    fun onSave() {
        val form = _uiState.value.form
        when {
            form.namaPembeli.isBlank() -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama pembeli wajib diisi")) }
            form.namaPembeli.length > 100 -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama pembeli maksimal 100 karakter")) }
            form.jumlah < 1 -> _uiState.update { it.copy(form = it.form.copy(jumlahError = "Jumlah minimal 1")) }
            form.id == null && form.sesiLiveId == null -> _uiState.update { it.copy(form = it.form.copy(errorMessage = "Sesi live wajib dipilih")) }
            form.id == null && form.produkId == null -> _uiState.update { it.copy(form = it.form.copy(errorMessage = "Produk wajib dipilih")) }
            else -> savePesanan(form)
        }
    }

    private fun savePesanan(form: PesananFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true, errorMessage = null)) }
        viewModelScope.launch {
            if (form.id == null) {
                // CREATE: validasi stok dari produk terpilih
                when (val produkResult = pesananRepository.getProdukById(form.produkId!!)) {
                    is Resource.Success -> {
                        val produk = produkResult.data
                        if (form.jumlah > produk.stok) {
                            _uiState.update { it.copy(form = it.form.copy(errorMessage = "Stok tidak cukup (tersisa ${produk.stok})", isSaving = false)) }
                            return@launch
                        }
                        val result = pesananRepository.create(
                            form.sesiLiveId!!, form.produkId, form.namaPembeli.trim(),
                            form.jumlah, form.catatan.trim().ifEmpty { null }
                        )
                        handleSaveResult(result, form)
                    }
                    is Resource.Error -> _uiState.update { it.copy(form = it.form.copy(errorMessage = produkResult.message, isSaving = false)) }
                    is Resource.Loading -> {}
                }
            } else {
                // UPDATE: produk dan sesi live tidak bisa diubah
                if (form.statusPesanan == "Batal") {
                    _uiState.update { it.copy(form = it.form.copy(errorMessage = "Pesanan Batal tidak bisa diubah lagi", isSaving = false)) }
                    return@launch
                }
                val result = pesananRepository.update(
                    form.id, form.namaPembeli.trim(), form.jumlah,
                    form.catatan.trim().ifEmpty { null }, form.statusPembayaran, form.statusPesanan
                )
                handleSaveResult(result, form)
            }
        }
    }

    private fun handleSaveResult(result: Resource<PesananDto>, form: PesananFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
        when (result) {
            is Resource.Success -> {
                _uiState.update { it.copy(isFormVisible = false, form = PesananFormState(), message = if (form.id == null) "Pesanan berhasil ditambahkan" else "Pesanan berhasil diubah") }
                fetchPesanan()
            }
            is Resource.Error -> _uiState.update { it.copy(form = it.form.copy(errorMessage = result.message)) }
            is Resource.Loading -> {}
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            fetchPesanan(search = query)
        }
    }

    fun onSesiFilterChange(sesiId: Int?) {
        _uiState.update { it.copy(sesiFilter = sesiId) }
        fetchPesanan(sesiId = sesiId)
    }

    fun onStatusPembayaranFilterChange(status: String?) {
        _uiState.update { it.copy(statusPembayaranFilter = status) }
        fetchPesanan(statusPembayaran = status)
    }

    fun onStatusPesananFilterChange(status: String?) {
        _uiState.update { it.copy(statusPesananFilter = status) }
        fetchPesanan(statusPesanan = status)
    }

    /** Aksi cepat: ubah status pembayaran tanpa membuka form penuh. */
    fun onQuickPaymentChange(pesanan: PesananDto, newStatus: String) {
        if (pesanan.statusPesanan == "Batal") {
            _uiState.update { it.copy(message = "Pesanan Batal tidak bisa diubah lagi") }
            return
        }
        viewModelScope.launch {
            val result = pesananRepository.update(
                pesanan.id, pesanan.namaPembeli, pesanan.jumlah,
                pesanan.catatan, newStatus, pesanan.statusPesanan
            )
            when (result) {
                is Resource.Success -> {
                    fetchPesanan()
                    _uiState.update { state ->
                        state.copy(
                            items = state.items.map { if (it.id == pesanan.id) it.copy(statusPembayaran = newStatus) else it },
                            message = "Status pembayaran diperbarui"
                        )
                    }
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    /** Aksi cepat: ubah status pesanan tanpa membuka form penuh. */
    fun onQuickStatusChange(pesanan: PesananDto, newStatus: String) {
        if (pesanan.statusPesanan == "Batal") {
            _uiState.update { it.copy(message = "Pesanan Batal tidak bisa diubah lagi") }
            return
        }
        viewModelScope.launch {
            val result = pesananRepository.update(
                pesanan.id, pesanan.namaPembeli, pesanan.jumlah,
                pesanan.catatan, pesanan.statusPembayaran, newStatus
            )
            when (result) {
                is Resource.Success -> {
                    fetchPesanan()
                    _uiState.update { state ->
                        state.copy(
                            items = state.items.map { if (it.id == pesanan.id) it.copy(statusPesanan = newStatus) else it },
                            message = "Status pesanan diperbarui"
                        )
                    }
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    fun deletePesanan(pesanan: PesananDto) {
        viewModelScope.launch {
            when (val result = pesananRepository.delete(pesanan.id)) {
                is Resource.Success -> {
                    fetchPesanan()
                    _uiState.update { state ->
                        val sisa = state.items.filterNot { it.id == pesanan.id }
                        state.copy(items = sisa, isEmpty = sisa.isEmpty(), message = "Pesanan berhasil dihapus")
                    }
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    fun fetchPesanan(
        search: String? = _uiState.value.searchQuery.ifBlank { null },
        sesiId: Int? = _uiState.value.sesiFilter,
        statusPembayaran: String? = _uiState.value.statusPembayaranFilter,
        statusPesanan: String? = _uiState.value.statusPesananFilter
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = pesananRepository.getAll(search, sesiId, statusPembayaran, statusPesanan, 1, 20)) {
                is Resource.Success -> _uiState.update { it.copy(items = result.data.items, isLoading = false, isEmpty = result.data.items.isEmpty()) }
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                val container = application.container
                PesananViewModel(container.pesananRepository, container.sesiLiveRepository, container.produkRepository)
            }
        }
    }
}