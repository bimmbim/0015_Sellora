package com.bimabaraja.sellora.ui.sesilive

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.data.repository.SesiLiveRepository
import com.bimabaraja.sellora.util.Resource
import com.bimabaraja.sellora.util.Formatters
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime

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
    private val sesiLiveRepository: SesiLiveRepository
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
                    jamMulai = sesiLive.jamMulai,
                    jamSelesai = sesiLive.jamSelesai,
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

    private fun saveSesiLive(form: SesiLiveFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true)) }
        viewModelScope.launch {
            val judul = form.judul.trim()
            val platform = form.platform.trim()
            val tanggal = form.tanggal.trim()
            val jamMulai = form.jamMulai.trim()
            val jamSelesai = form.jamSelesai?.trim() ?: null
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

    fun fetchSesiLive(search: String? = null, platform: String? = null, status: String? = null) {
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
                is Resource.Success -> _uiState.update { state ->
                    val sisa = state.items.filterNot { it.id == sesiLive.id }
                    state.copy(
                        items = sisa,
                        isEmpty = sisa.isEmpty(),
                        message = "Sesi live berhasil dihapus"
                    )
                }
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
                SesiLiveViewModel(application.container.sesiLiveRepository)
            }
        }
    }
}