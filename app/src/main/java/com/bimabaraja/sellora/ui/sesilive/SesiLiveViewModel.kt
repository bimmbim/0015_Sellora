package com.bimabaraja.sellora.ui.sesilive

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.local.FileStorage
import com.bimabaraja.sellora.data.remote.dto.ApiPaginatedData
import com.bimabaraja.sellora.data.remote.dto.PesananDto
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.data.repository.PesananRepository
import com.bimabaraja.sellora.data.repository.SesiLiveRepository
import com.bimabaraja.sellora.util.Formatters
import com.bimabaraja.sellora.util.Resource
import java.io.File
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

data class SesiLiveUiState(
    val items: List<SesiLiveDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val searchQuery: String = "",
    val platformFilter: String = "",
    val statusFilter: String = "",
    val isFormVisible: Boolean = false,
    val form: SesiLiveFormState = SesiLiveFormState(),
    val message: String? = null
)

data class SesiLiveFormState(
    val id: Int? = null,
    val judul: String = "",
    val judulError: String? = null,
    val tanggal: String = "",
    val tanggalError: String? = null,
    val jamMulai: String = "",
    val jamMulaiError: String? = null,
    val jamSelesai: String? = null,
    val jamSelesaiError: String? = null,
    val platform: String = "TikTok",
    val status: String = "Direncanakan",
    val catatan: String = "",
    val isSaving: Boolean = false
)

class SesiLiveViewModel(
    private val sesiLiveRepository: SesiLiveRepository,
    private val pesananRepository: PesananRepository,
    private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(SesiLiveUiState())
    val uiState: StateFlow<SesiLiveUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init { fetchSesiLive() }

    fun openCreateForm() {
        _uiState.update {
            it.copy(isFormVisible = true, form = SesiLiveFormState())
        }
    }

    fun openEditForm(sesiLive: SesiLiveDto) {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = SesiLiveFormState(
                    id = sesiLive.id,
                    judul = sesiLive.judul,
                    tanggal = sesiLive.tanggal,
                    jamMulai = normalizeTime(sesiLive.jamMulai),
                    jamSelesai = sesiLive.jamSelesai?.let(::normalizeTime),
                    platform = sesiLive.platform,
                    status = sesiLive.status,
                    catatan = sesiLive.catatan ?: ""
                )
            )
        }
    }

    fun closeForm() {
        _uiState.update { it.copy(isFormVisible = false, form = SesiLiveFormState()) }
    }

    fun onJudulChange(judul: String) {
        _uiState.update { it.copy(form = it.form.copy(judul = judul, judulError = null)) }
    }

    fun onTanggalChange(tanggal: String) {
        _uiState.update { it.copy(form = it.form.copy(tanggal = tanggal, tanggalError = null)) }
    }

    fun onJamMulaiChange(jamMulai: String) {
        _uiState.update { it.copy(form = it.form.copy(jamMulai = jamMulai, jamMulaiError = null)) }
    }

    fun onJamSelesaiChange(jamSelesai: String?) {
        _uiState.update { it.copy(form = it.form.copy(jamSelesai = jamSelesai, jamSelesaiError = null)) }
    }

    fun onPlatformChange(platform: String) {
        _uiState.update { it.copy(form = it.form.copy(platform = platform)) }
    }

    fun onStatusChange(status: String) {
        _uiState.update { it.copy(form = it.form.copy(status = status)) }
    }

    fun onCatatanChange(catatan: String) {
        _uiState.update { it.copy(form = it.form.copy(catatan = catatan)) }
    }

    private fun validateForm(form: SesiLiveFormState): SesiLiveFormState {
        var f = form
        if (f.judul.isBlank()) {
            f = f.copy(judulError = "Judul wajib diisi")
        } else if (f.judul.length > 100) {
            f = f.copy(judulError = "Judul maksimal 100 karakter")
        }
        if (f.tanggal.isBlank()) {
            f = f.copy(tanggalError = "Tanggal wajib diisi")
        } else {
            try {
                LocalDate.parse(f.tanggal)
            } catch (e: Exception) {
                f = f.copy(tanggalError = "Format tanggal harus yyyy-MM-dd")
            }
        }
        if (f.jamMulai.isBlank()) {
            f = f.copy(jamMulaiError = "Jam mulai wajib diisi")
        } else {
            try {
                LocalTime.parse(f.jamMulai)
            } catch (e: Exception) {
                f = f.copy(jamMulaiError = "Format jam harus HH:mm")
            }
        }
        if (f.jamSelesai != null && !f.jamSelesai.isBlank()) {
            try {
                val mulai = LocalTime.parse(f.jamMulai)
                val selesai = LocalTime.parse(f.jamSelesai)
                if (selesai.isBefore(mulai) || selesai == mulai) {
                    f = f.copy(jamSelesaiError = "Jam selesai tidak boleh lebih awal dari jam mulai")
                }
            } catch (e: Exception) {
                f = f.copy(jamSelesaiError = "Format jam harus HH:mm")
            }
        }
        return f
    }

    fun onSave() {
        val validated = validateForm(_uiState.value.form)
        if (validated.judulError != null ||
            validated.tanggalError != null ||
            validated.jamMulaiError != null ||
            validated.jamSelesaiError != null
        ) {
            _uiState.update { it.copy(form = validated) }
            return
        }
        saveSesiLive(validated)
    }

    private fun normalizeTime(value: String): String = value.trim().let { if (it.length >= 5) it.substring(0, 5) else it }

    private fun saveSesiLive(form: SesiLiveFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true)) }
        viewModelScope.launch {
            val judul = form.judul.trim()
            val platform = form.platform.trim()
            val tanggal = form.tanggal.trim()
            val jamMulai = normalizeTime(form.jamMulai)
            val jamSelesai = form.jamSelesai?.takeIf { it.isNotBlank() }?.let(::normalizeTime)
            val status = form.status.trim()
            val catatan = form.catatan.trim().ifEmpty { null }
            val result = if (form.id == null) {
                sesiLiveRepository.create(judul, platform, tanggal, jamMulai, jamSelesai, status, catatan)
            } else {
                sesiLiveRepository.update(form.id, judul, platform, tanggal, jamMulai, jamSelesai, status, catatan)
            }
            _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
            when (result) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isFormVisible = false, form = SesiLiveFormState(), message = if (form.id == null) "Sesi live berhasil ditambahkan" else "Sesi live berhasil diubah") }
                    fetchSesiLive()
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            fetchSesiLive(search = query.ifBlank { null }, platform = _uiState.value.platformFilter.ifBlank { null }, status = _uiState.value.statusFilter.ifBlank { null })
        }
    }

    fun onPlatformFilterChange(platform: String) {
        _uiState.update { it.copy(platformFilter = platform) }
        fetchSesiLive(search = _uiState.value.searchQuery.ifBlank { null }, platform = platform.ifBlank { null }, status = _uiState.value.statusFilter.ifBlank { null })
    }

    fun onStatusFilterChange(status: String) {
        _uiState.update { it.copy(statusFilter = status) }
        fetchSesiLive(search = _uiState.value.searchQuery.ifBlank { null }, platform = _uiState.value.platformFilter.ifBlank { null }, status = status.ifBlank { null })
    }

    fun fetchSesiLive(
        search: String? = _uiState.value.searchQuery.ifBlank { null },
        platform: String? = _uiState.value.platformFilter.ifBlank { null },
        status: String? = _uiState.value.statusFilter.ifBlank { null }
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = sesiLiveRepository.getAll(search, platform, status)
            when (result) {
                is Resource.Success -> _uiState.update { it.copy(items = result.data, isLoading = false, isEmpty = result.data.isEmpty()) }
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun deleteSesiLive(sesiLive: SesiLiveDto) {
        viewModelScope.launch {
            when (val result = sesiLiveRepository.delete(sesiLive.id)) {
                is Resource.Success -> {
                    fetchSesiLive()
                    _uiState.update { state ->
                        val sisa = state.items.filterNot { it.id == sesiLive.id }
                        state.copy(
                            items = sisa,
                            isEmpty = sisa.isEmpty(),
                            message = "Sesi live berhasil dihapus"
                        )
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

    fun exportRekap(context: Context, sesiLive: SesiLiveDto) {
        val formatter = DateTimeFormatter.ofPattern("yyyyMMdd", Locale.getDefault())
        val tanggal = LocalDate.parse(sesiLive.tanggal).format(formatter)
        val fileName = "rekap_sesi_${sesiLive.id}_$tanggal.csv".replace(" ", "_")

        viewModelScope.launch {
            val result = pesananRepository.getAll(sesiId = sesiLive.id, page = 1, limit = 200)
            when (result) {
                is Resource.Success -> {
                    val pesanans = result.data.items
                    val lines = mutableListOf<String>()
                    lines.add("Nama Pembeli,Produk,Jumlah,Harga Total,Status Pembayaran,Status Pesanan")
                    for (pesanan in pesanans) {
                        val line = "${pesanan.namaPembeli},${pesanan.produkNama},${pesanan.jumlah},${pesanan.totalHarga},${pesanan.statusPembayaran},${pesanan.statusPesanan}"
                        lines.add(line)
                    }
                    val totalOmzet = pesanans
                        .filter { p -> p.statusPembayaran == "Dibayar" && p.statusPesanan != "Batal" }
                        .fold(0.0) { acc, p -> acc + p.totalHarga.toDouble() }
                    val csvContent = lines.joinToString("\n") + "\nTotal Omzet: ${Formatters.formatRupiah(totalOmzet)}"

                    try {
                        val exportedFile = FileStorage.exportRekapCsv(context, fileName, csvContent)
                        _uiState.update { it.copy(message = "Rekap berhasil diekspor: ${exportedFile.name}") }
                    } catch (e: Exception) {
                        Log.e("SesiLiveViewModel", "Gagal mengekspor rekap", e)
                        _uiState.update { it.copy(message = "Gagal mengekspor rekap: ${e.message}") }
                    }
                }
                is Resource.Error -> _uiState.update { it.copy(message = result.message) }
                is Resource.Loading -> {}
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                SesiLiveViewModel(
                    application.container.sesiLiveRepository,
                    application.container.pesananRepository,
                    application.applicationContext
                )
            }
        }
    }
}