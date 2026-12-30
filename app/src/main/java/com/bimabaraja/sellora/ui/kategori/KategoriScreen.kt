package com.bimabaraja.sellora.ui.kategori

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
import kotlinx.coroutines.delay
import com.bimabaraja.sellora.data.remote.dto.KategoriDto
import com.bimabaraja.sellora.ui.components.*

@Composable
fun KategoriScreen(viewModel: KategoriViewModel = viewModel(factory = KategoriViewModel.Factory)) {
    val state by viewModel.uiState.collectAsState()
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
            topBar = { SellTopBar(title = "Kategori") },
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
    // Nike: 16dp radius = AGENTS.md guideline; elevasi halus
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onEdit)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(kategori.namaKategori, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                if (!kategori.deskripsi.isNullOrBlank()) {
                    Text(kategori.deskripsi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Ubah kategori") }
            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Hapus kategori", tint = MaterialTheme.colorScheme.error) }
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
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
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
