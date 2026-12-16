package com.bimabaraja.sellora.ui.sesilive

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.util.Formatters
import kotlinx.coroutines.delay

@Composable
fun SesiLiveScreen(
    userRole: String = "owner",
    onNavigateToDetail: (Int) -> Unit = {},
    viewModel: SesiLiveViewModel = viewModel(factory = SesiLiveViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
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
                        }
                    }
                }
            }
        }
    }

    if (sesiToDelete != null && !state.isFormVisible) {
        ConfirmDialog(
            title = "Hapus Sesi Live",
            message = "Yakin ingin menghapus sesi ${sesiToDelete?.judul}?",
            onConfirm = { sesiToDelete?.let(viewModel::deleteSesiLive); sesiToDelete = null },
            onDismiss = { sesiToDelete = null }
        )
    }
}

@Composable
private fun SesiLiveCard(
    sesiLive: SesiLiveDto,
    userRole: String,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    sesiLive.judul,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                StatusChip(status = sesiLive.status)
                if (userRole == "owner") {
                    IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Ubah sesi") }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Default.Delete, contentDescription = "Hapus sesi", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("${sesiLive.platform} | ${sesiLive.tanggal} | ${sesiLive.jamMulai}", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(4.dp))
            Text("${sesiLive.jumlahPesanan} pesanan", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (userRole == "owner") {
                Spacer(Modifier.height(4.dp))
                Text("Total Omzet: ${Formatters.formatRupiah(sesiLive.totalOmzet)}", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun SesiLiveForm(
    state: SesiLiveFormState,
    onJudulChange: (String) -> Unit,
    onPlatformChange: (String) -> Unit,
    onTanggalChange: (String) -> Unit,
    onJamMulaiChange: (String) -> Unit,
    onJamSelesaiChange: (String?) -> Unit,
    onStatusChange: (String) -> Unit,
    onCatatanChange: (String) -> Unit,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    Scaffold(topBar = {
        SellTopBar(
            title = if (state.id == null) "Tambah Sesi Live" else "Ubah Sesi Live",
            canNavigateBack = true,
            onNavigateBack = onClose
        )
    }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FormTextField(value = state.judul, onValueChange = onJudulChange, label = "Judul",
                errorText = state.judulError, placeholder = "Contoh: Live Ramadhan")
            FormTextField(value = state.tanggal, onValueChange = onTanggalChange, label = "Tanggal (yyyy-MM-dd)",
                errorText = state.tanggalError, placeholder = "2026-12-05")
            FormTextField(value = state.jamMulai, onValueChange = onJamMulaiChange, label = "Jam Mulai (HH:mm)",
                errorText = state.jamMulaiError, placeholder = "19:00")
            FormTextField(value = state.jamSelesai ?: "", onValueChange = { onJamSelesaiChange(it) },
                label = "Jam Selesai (opsional)", placeholder = "21:00",
                errorText = state.jamSelesaiError)
            FormTextField(value = state.catatan, onValueChange = onCatatanChange, label = "Catatan (opsional)",
                singleLine = false, maxLines = 3)
            Text("Platform", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            FilterChipRow(
                options = listOf("TikTok", "Shopee"),
                selectedOption = state.platform,
                onOptionSelected = onPlatformChange,
                modifier = Modifier.padding(0.dp)
            )
            Text("Status", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            FilterChipRow(
                options = listOf("Direncanakan", "Berlangsung", "Selesai"),
                selectedOption = state.status,
                onOptionSelected = onStatusChange,
                modifier = Modifier.padding(0.dp)
            )
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan Sesi Live", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}