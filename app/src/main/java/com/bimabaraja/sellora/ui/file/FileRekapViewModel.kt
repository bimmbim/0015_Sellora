package com.bimabaraja.sellora.ui.file

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.local.FileStorage
import com.bimabaraja.sellora.data.local.RekapFile
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class FileRekapUiState(
    val files: List<RekapFile> = emptyList(),
    val selectedFile: String? = null,
    val fileContent: List<List<String>> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class FileRekapViewModel(
    private val applicationContext: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(FileRekapUiState())
    val uiState: StateFlow<FileRekapUiState> = _uiState.asStateFlow()

    init { loadFiles() }

    fun loadFiles() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val files = FileStorage.listRekapFiles(applicationContext)
            _uiState.update { it.copy(files = files, isLoading = false) }
        }
    }

    fun openFile(fileName: String) {
        if (_uiState.value.selectedFile == fileName) {
            _uiState.update { it.copy(selectedFile = null, fileContent = emptyList()) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(selectedFile = fileName, isLoading = true) }
            val content = FileStorage.readRekapFile(applicationContext, fileName)
            _uiState.update { it.copy(fileContent = content, isLoading = false, selectedFile = fileName) }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                FileRekapViewModel(application.applicationContext)
            }
        }
    }
}