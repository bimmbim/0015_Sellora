package com.bimabaraja.sellora.ui.kategori

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.KategoriDto
import com.bimabaraja.sellora.data.repository.KategoriRepository
import com.bimabaraja.sellora.util.Resource
import kotlinx.coroutines.delay
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class KategoriUiState(
    val items: List<KategoriDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val searchQuery: String = "",
    val isFormVisible: Boolean = false,
    val form: KategoriFormState = KategoriFormState(),
    val message: String? = null
)

data class KategoriFormState(
    val id: Int? = null,
    val nama: String = "",
    val deskripsi: String = "",
    val namaError: String? = null,
    val errorMessage: String? = null,
    val isSaving: Boolean = false
)

class KategoriViewModel(
    private val kategoriRepository: KategoriRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(KategoriUiState())
    val uiState: StateFlow<KategoriUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init { fetchKategori() }

    fun openCreateForm() {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = KategoriFormState()
            )
        }
    }

    fun openEditForm(kategori: KategoriDto) {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = KategoriFormState(
                    id = kategori.id,
                    nama = kategori.namaKategori,
                    deskripsi = kategori.deskripsi ?: ""
                )
            )
        }
    }

    fun closeForm() {
        _uiState.update { it.copy(isFormVisible = false, form = KategoriFormState()) }
    }

    fun onNamaChange(nama: String) {
        _uiState.update { it.copy(form = it.form.copy(nama = nama, namaError = null)) }
    }

    fun onDeskripsiChange(deskripsi: String) {
        _uiState.update { it.copy(form = it.form.copy(deskripsi = deskripsi, errorMessage = null)) }
    }

    fun onSave() {
        val form = _uiState.value.form
        when {
            form.nama.isBlank() -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama kategori wajib diisi")) }
            form.nama.length > 50 -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama kategori maksimal 50 karakter")) }
            else -> saveKategori(form)
        }
    }

    private fun saveKategori(form: KategoriFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true, errorMessage = null)) }
        viewModelScope.launch {
            val nama = form.nama.trim()
            val deskripsi = form.deskripsi.trim().ifEmpty { null }
            val result = if (form.id == null) {
                kategoriRepository.create(nama, deskripsi)
            } else {
                kategoriRepository.update(form.id, nama, deskripsi)
            }
            _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
            when (result) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isFormVisible = false, form = KategoriFormState(), message = if (form.id == null) "Kategori berhasil ditambahkan" else "Kategori berhasil diubah") }
                    fetchKategori()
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
            fetchKategori(query)
        }
    }

    fun deleteKategori(kategori: KategoriDto) {
        viewModelScope.launch {
            when (val result = kategoriRepository.delete(kategori.id)) {
                is Resource.Success -> {
                    fetchKategori()
                    _uiState.update { state ->
                        val sisa = state.items.filterNot { it.id == kategori.id }
                        state.copy(
                        items = sisa,
                        isEmpty = sisa.isEmpty(),
                        message = "Kategori berhasil dihapus"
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

    fun fetchKategori(search: String? = _uiState.value.searchQuery) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = kategoriRepository.getAll(search)
            when (result) {
                is Resource.Success -> _uiState.update { it.copy(items = result.data, isLoading = false, isEmpty = result.data.isEmpty()) }
                is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                KategoriViewModel(application.container.kategoriRepository)
            }
        }
    }
}
