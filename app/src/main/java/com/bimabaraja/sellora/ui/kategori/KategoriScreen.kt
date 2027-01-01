package com.bimabaraja.sellora.ui.kategori

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import kotlinx.coroutines.delay
import com.bimabaraja.sellora.data.remote.dto.KategoriDto
import com.bimabaraja.sellora.ui.components.*

@Composable
fun KategoriScreen(
    onNavigateBack: () -> Unit = {},
    viewModel: KategoriViewModel = viewModel(factory = KategoriViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    RefreshOnResume { viewModel.fetchKategori() }
    var kategoriToDelete by remember { mutableStateOf<KategoriDto?>(null) }

    LaunchedEffect(state.message) {
        if (state.message != null) {
            delay(2500)
            viewModel.clearMessage()
        }
    }

    if (kategoriToDelete != null) {
        ConfirmDialog(
            title = "Hapus Kategori",
            message = "Yakin ingin menghapus kategori ${kategoriToDelete?.namaKategori}?",
            onConfirm = { kategoriToDelete?.let(viewModel::deleteKategori); kategoriToDelete = null },
            onDismiss = { kategoriToDelete = null }
        )
    }

    if (state.isFormVisible) {
        KategoriForm(
            state = state.form,
            onNamaChange = viewModel::onNamaChange,
            onDeskripsiChange = viewModel::onDeskripsiChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            topBar = { SellTopBar(title = "Kategori", canNavigateBack = true, onNavigateBack = onNavigateBack) },
            floatingActionButton = {
                FloatingActionButton(onClick = viewModel::openCreateForm) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah kategori")
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari kategori",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 16.dp))
                }
                when {
                    state.isLoading -> LoadingState(Modifier.weight(1f))
                    state.errorMessage != null -> ErrorState(
                        message = state.errorMessage ?: "Tidak dapat memuat kategori",
                        onRetry = { viewModel.fetchKategori() },
                        modifier = Modifier.weight(1f)
                    )
                    state.isEmpty -> EmptyState(
                        title = "Kategori belum ada",
                        description = "Tambahkan kategori untuk mengelompokkan produk.",
                        modifier = Modifier.weight(1f)
                    )
                    else -> LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(state.items, key = { it.id }) { kategori ->
                            KategoriCard(
                                kategori = kategori,
                                onEdit = { viewModel.openEditForm(kategori) },
                                onDelete = { kategoriToDelete = kategori }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KategoriCard(kategori: KategoriDto, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(Modifier.size(48.dp), shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) {
                    Text(kategori.namaKategori.take(1).uppercase(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(kategori.namaKategori, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 2)
                Text(kategori.deskripsi?.takeIf { it.isNotBlank() } ?: "Tanpa deskripsi", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
            }
            IconButton(onClick = onEdit, modifier = Modifier.size(48.dp)) { Icon(Icons.Default.Edit, contentDescription = "Ubah kategori") }
            IconButton(onClick = onDelete, modifier = Modifier.size(48.dp)) { Icon(Icons.Default.Delete, contentDescription = "Hapus kategori", tint = MaterialTheme.colorScheme.error) }
        }
    }
}

@Composable
private fun KategoriForm(
    state: KategoriFormState,
    onNamaChange: (String) -> Unit,
    onDeskripsiChange: (String) -> Unit,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    Scaffold(topBar = { SellTopBar(title = if (state.id == null) "Tambah Kategori" else "Ubah Kategori", canNavigateBack = true, onNavigateBack = onClose) }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).imePadding().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FormTextField(value = state.nama, onValueChange = onNamaChange, label = "Nama kategori", errorText = state.namaError, placeholder = "Contoh: Pakaian")
            FormTextField(value = state.deskripsi, onValueChange = onDeskripsiChange, label = "Deskripsi (opsional)", singleLine = false, maxLines = 4)
            state.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}
