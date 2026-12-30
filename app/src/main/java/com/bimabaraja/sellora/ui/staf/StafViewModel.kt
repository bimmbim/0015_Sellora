package com.bimabaraja.sellora.ui.staf

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.StafDto
import com.bimabaraja.sellora.data.repository.StafRepository
import com.bimabaraja.sellora.util.Resource
import com.bimabaraja.sellora.util.UserActivityLogger
import androidx.compose.material3.SnackbarHostState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.isActive
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

data class StafUiState(
    val items: List<StafDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false,
    val searchQuery: String = "",
    val isFormVisible: Boolean = false,
    val form: StafFormState = StafFormState(),
    val message: String? = null

data class StafFormState(
    val id: Int? = null,
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val namaError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isSaving: Boolean = false
)

class StafViewModel(
    private val stafRepository: StafRepository,
    private val currentUserId: Int? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(StafUiState())
    val uiState: StateFlow<StafUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init { fetchStaf() }

    fun openCreateForm() {
        _uiState.update { it.copy(isFormVisible = true, form = StafFormState()) }
    }

    fun openEditForm(staf: StafDto) {
        _uiState.update {
            it.copy(
                isFormVisible = true,
                form = StafFormState(id = staf.id, nama = staf.nama, email = staf.email)
            )
        }
    }

    fun closeForm() {
        _uiState.update { it.copy(isFormVisible = false, form = StafFormState()) }
    }

    fun onNamaChange(nama: String) {
        _uiState.update { it.copy(form = it.form.copy(nama = nama, namaError = null)) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(form = it.form.copy(email = email, emailError = null)) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(form = it.form.copy(password = password, passwordError = null)) }
    }

    fun onSave() {
        val form = _uiState.value.form
        val emailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(form.email).matches()
        when {
            form.nama.isBlank() -> _uiState.update { it.copy(form = it.form.copy(namaError = "Nama wajib diisi")) }
            form.email.isBlank() -> _uiState.update { it.copy(form = it.form.copy(emailError = "Email wajib diisi")) }
            !emailValid -> _uiState.update { it.copy(form = it.form.copy(emailError = "Format email tidak valid")) }
            form.id == null && form.password.length < 8 -> _uiState.update { it.copy(form = it.form.copy(passwordError = "Password minimal 8 karakter")) }
            form.id != null && form.password.isNotBlank() && form.password.length < 8 -> _uiState.update { it.copy(form = it.form.copy(passwordError = "Password minimal 8 karakter")) }
            else -> {
                UserActivityLogger.logCreate(
                    entity = "staf",
                    id = form.id ?: 0,
                    details = "Nama: ${form.nama}, Email: ${form.email}"
                )
                saveStaf(form)
            }
        }
    }

    private fun saveStaf(form: StafFormState) {
        _uiState.update { it.copy(form = it.form.copy(isSaving = true)) }
        viewModelScope.launch {
            val result = if (form.id == null) {
                stafRepository.create(form.nama.trim(), form.email.trim(), form.password)
            } else {
                stafRepository.update(form.id, form.nama.trim(), form.email.trim(), form.password.ifBlank { null })
            }
            _uiState.update { it.copy(form = it.form.copy(isSaving = false)) }
            when (result) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isFormVisible = false, form = StafFormState(), message = if (form.id == null) "Staf berhasil ditambahkan" else "Staf berhasil diubah") }
                    fetchStaf()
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
            fetchStaf(query)
        }
    }

    fun clearSearchQuery() {
        _uiState.update { it.copy(searchQuery = "") }
    }

    fun fetchStaf(search: String? = null) {
        viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true, errorMessage = null) }
                val result = stafRepository.getAll(search?.ifBlank { null })
                when (result) {
                    is Resource.Success -> _uiState.update { it.copy(items = result.data, isLoading = false, isEmpty = result.data.isEmpty()) }
                    is Resource.Error -> _uiState.update { it.copy(isLoading = false, errorMessage = result.message, isEmpty = false) }
                    is Resource.Loading -> _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
    }

    fun deleteStaf(staf: StafDto) {
        if (staf.id == currentUserId) {
            _uiState.update { it.copy(message = "Tidak dapat menghapus akun sendiri") }
            return
        }
        UserActivityLogger.logDelete(
            entity = "staf",
            id = staf.id,
            details = "Staf: ${staf.nama} (ID: ${staf.id})"
        )
        // Tampilkan undo snackbar setelah delay singkat
        _uiState.update { it.copy(undoSnackbar = UndoSnackbarState(showUndo = true, action = { fetchStaf() })) }
        viewModelScope.launch {
            when (val result = stafRepository.delete(staf.id)) {
                is Resource.Success -> _uiState.update { state ->
                    val sisa = state.items.filterNot { it.id == staf.id }
                    state.copy(items = sisa, isEmpty = sisa.isEmpty(), message = "Staf berhasil dihapus",
                        undoSnackbar = UndoSnackbarState(showUndo = true, action = { fetchStaf() }))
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
        fun factory(currentUserId: Int?): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                StafViewModel(application.container.stafRepository, currentUserId)
            }
        }
    }
}

// State untuk undo snackbar setelah penghapusan
data class UndoSnackbarState(
    var showUndo: Boolean = false,
    var action: (() -> Unit)? = null
)