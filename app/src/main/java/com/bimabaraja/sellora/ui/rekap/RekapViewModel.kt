package com.bimabaraja.sellora.ui.rekap

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bimabaraja.sellora.SelloraApplication
import com.bimabaraja.sellora.data.remote.dto.ProdukTerlarisDto
import com.bimabaraja.sellora.data.remote.dto.RekapDto
import com.bimabaraja.sellora.data.remote.dto.RekapSesiDto
import com.bimabaraja.sellora.data.repository.RekapRepository
import com.bimabaraja.sellora.util.Resource
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class RekapUiState(
    val ringkasan: RekapDto? = null,
    val sesiList: List<RekapSesiDto> = emptyList(),
    val produkTerlaris: List<ProdukTerlarisDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class RekapViewModel(
    private val rekapRepository: RekapRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RekapUiState())
    val uiState: StateFlow<RekapUiState> = _uiState.asStateFlow()

    init { fetchRekap() }

    fun fetchRekap() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val ringkasanResult = rekapRepository.getRekapRingkasan()
            val sesiResult = rekapRepository.getRekapSesi()
            val produkResult = rekapRepository.getRekapProdukTerlaris()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    ringkasan = when (ringkasanResult) {
                        is Resource.Success -> ringkasanResult.data
                        else -> it.ringkasan
                    },
                    sesiList = when (sesiResult) {
                        is Resource.Success -> sesiResult.data
                        else -> it.sesiList
                    },
                    produkTerlaris = when (produkResult) {
                        is Resource.Success -> produkResult.data
                        else -> it.produkTerlaris
                    },
                    errorMessage = (ringkasanResult as? Resource.Error)?.message
                        ?: (sesiResult as? Resource.Error)?.message
                        ?: (produkResult as? Resource.Error)?.message
                )
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SelloraApplication)
                RekapViewModel(application.container.rekapRepository)
            }
        }
    }
}