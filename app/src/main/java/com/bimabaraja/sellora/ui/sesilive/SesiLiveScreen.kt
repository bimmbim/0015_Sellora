package com.bimabaraja.sellora.ui.sesilive

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.ui.components.*
import kotlinx.coroutines.delay

@Composable
fun SesiLiveScreen(
    userRole: String = "owner",
    onNavigateToDetail: (Int) -> Unit = {},
    viewModel: SesiLiveViewModel = viewModel(factory = SesiLiveViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val localContext = LocalContext.current
    var sesiToDelete by remember { mutableStateOf<SesiLiveDto?>(null) }

    LaunchedEffect(state.message) {
        if (state.message != null) {
            delay(2500)
            viewModel.clearMessage()
        }
    }

    if (state.isFormVisible) {
        SesiLiveForm(
            state = state.form,
            onJudulChange = viewModel::onJudulChange,
            onPlatformChange = viewModel::onPlatformChange,
            onTanggalChange = viewModel::onTanggalChange,
            onJamMulaiChange = viewModel::onJamMulaiChange,
            onJamSelesaiChange = viewModel::onJamSelesaiChange,
            onStatusChange = viewModel::onStatusChange,
            onCatatanChange = viewModel::onCatatanChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            topBar = {
                SellTopBar(title = "Sesi Live", actions = {
                    if (userRole == "owner") {
                        IconButton(onClick = viewModel::openCreateForm) {
                            Icon(Icons.Default.Add, contentDescription = "Tambah Sesi Live")
                        }
                    }
                })
            },
            floatingActionButton = {
                if (userRole == "owner") {
                    FloatingActionButton(onClick = viewModel::openCreateForm) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah Sesi Live")
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari judul sesi...",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                FilterChipRow(
                    options = listOf("Semua", "TikTok", "Shopee"),
                    selectedOption = if (state.platformFilter.isEmpty()) "Semua" else state.platformFilter,
                    onOptionSelected = { platform ->
                        viewModel.onPlatformFilterChange(if (platform == "Semua") "" else platform)
                    },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                FilterChipRow(
                    options = listOf("Semua", "Direncanakan", "Berlangsung", "Selesai"),
                    selectedOption = if (state.statusFilter.isEmpty()) "Semua" else state.statusFilter,
                    onOptionSelected = { status ->
                        viewModel.onStatusFilterChange(if (status == "Semua") "" else status)
                    },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 16.dp))
                }
                when {
                    state.isLoading -> LoadingState(Modifier.weight(1f))
                    state.errorMessage != null -> ErrorState(
                        message = state.errorMessage ?: "Tidak dapat memuat sesi live",
                        onRetry = { viewModel.fetchSesiLive() },
                        modifier = Modifier.weight(1f)
                    )
                    state.isEmpty -> EmptyState(
                        title = "Sesi Live belum ada",
                        description = "Tambahkan sesi live untuk mulai mencatat pesanan.",
                        modifier = Modifier.weight(1f)
                    )
                    else -> LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(state.items, key = { it.id }) { sesiLive ->
                            SesiLiveCard(
                                sesiLive = sesiLive,
                                userRole = userRole,
                                onClick = { onNavigateToDetail(sesiLive.id) },
                                onEdit = { viewModel.openEditForm(sesiLive) },
                                onDelete = { sesiToDelete = sesiLive }
                            )
                            if (userRole == "owner") {
                                IconButton(onClick = { viewModel.exportRekap(localContext, sesiLive) }) {
                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = "Ekspor Rekap"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val target = sesiToDelete
    if (target != null) {
        ConfirmDialog(
            title = "Hapus Sesi Live",
            message = "Yakin ingin menghapus sesi ${target.judul}?",
            onConfirm = {
                viewModel.deleteSesiLive(target)
                sesiToDelete = null
            },
            onDismiss = { sesiToDelete = null }
        )
    }
}