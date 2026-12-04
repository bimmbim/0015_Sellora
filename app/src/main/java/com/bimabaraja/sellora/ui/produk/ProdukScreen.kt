package com.bimabaraja.sellora.ui.produk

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
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.ui.theme.*

@Composable
fun ProdukScreen(
    userRole: String = "owner",
    onNavigateToForm: (Int?) -> Unit = {},
    onNavigateToDetail: (Int) -> Unit = {}
) {
    val viewModel: ProdukViewModel = viewModel(factory = ProdukViewModel.Factory)
    val state by viewModel.uiState.collectAsState()
    var produkToDelete by remember { mutableStateOf<ProdukDto?>(null) }

    // Message auto-clear
    LaunchedEffect(state.message) {
        if (state.message != null) {
            kotlinx.coroutines.delay(2500)
            viewModel.clearMessage()
        }
    }

    // Delete confirmation dialog
    if (produkToDelete != null) {
        ConfirmDialog(
            title = "Hapus Produk",
            message = "Yakin ingin menghapus produk ${produkToDelete?.nama}?",
            onConfirm = { produkToDelete?.let(viewModel::deleteProduk); produkToDelete = null },
            onDismiss = { produkToDelete = null }
        )
    }

    // Form visibility
    if (state.isFormVisible) {
        ProdukForm(
            state = state.form,
            onNamaChange = viewModel::onNamaChange,
            onKategoriChange = viewModel::onKategoriChange,
            onHargaChange = viewModel::onHargaChange,
            onStokChange = viewModel::onStokChange,
            onDeskripsiChange = viewModel::onDeskripsiChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            topBar = {
                if (userRole == "owner") {
                    SellTopBar(
                        title = "Katalog Produk",
                        actions = {
                            IconButton(onClick = { viewModel.openCreateForm() }) {
                                Icon(Icons.Default.Add, contentDescription = "Tambah produk")
                            }
                        }
                    )
                } else {
                    SellTopBar(title = "Katalog Produk")
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari produk",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 16.dp))
                }

                when {
                    state.isLoading -> LoadingState(Modifier.weight(1f))
                    state.errorMessage != null -> ErrorState(
                        message = state.errorMessage ?: "Tidak dapat memuat produk",
                        onRetry = { viewModel.fetchProduk() },
                        modifier = Modifier.weight(1f)
                    )
                    state.isEmpty -> EmptyState(
                        title = "Belum ada produk",
                        description = "Tambahkan produk untuk memulai katalog.",
                        modifier = Modifier.weight(1f)
                    )
                    else -> LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(state.items, key = { it.id }) { produk ->
                            ProdukCard(
                                produk = produk,
                                userRole = userRole,
                                onEdit = { viewModel.openEditForm(produk) },
                                onDelete = { produkToDelete = produk }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProdukCard(
    produk: ProdukDto,
    userRole: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().clickable(onClick = onEdit)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Info produk
            Column(Modifier.weight(1f)) {
                Text(produk.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "Rp${produk.harga.toString().replace(".", ",")}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    "Stok: ${produk.stok}",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (produk.stok > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error
                )
            }

            // Action buttons (hanya untuk owner)
            if (userRole == "owner") {
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Ubah produk") }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Hapus produk", tint = MaterialTheme.colorScheme.error) }
            }
        }
    }
}

@Composable
private fun ProdukForm(
    state: ProdukFormState,
    onNamaChange: (String) -> Unit,
    onKategoriChange: (Int) -> Unit,
    onHargaChange: (Int) -> Unit,
    onStokChange: (Int) -> Unit,
    onDeskripsiChange: (String) -> Unit,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    Scaffold(topBar = { SellTopBar(
        title = if (state.id == null) "Tambah Produk" else "Ubah Produk",
        canNavigateBack = true,
        onNavigateBack = onClose
    ) }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FormTextField(value = state.nama, onValueChange = onNamaChange, label = "Nama produk", errorText = state.namaError, placeholder = "Contoh: Beras Premium")
            FormTextField(value = state.kategoriId.toString(), onValueChange = {}, label = "Kategori", errorText = state.kategoriError, placeholder = "Pilih kategori")
            FormTextField(value = state.harga.toString(), onValueChange = { onHargaChange(it.toInt()) }, label = "Harga (Rp)", errorText = state.hargaError, placeholder = "Contoh: 15000")
            FormTextField(value = state.stok.toString(), onValueChange = { onStokChange(it.toInt()) }, label = "Stok", errorText = state.stokError, placeholder = "Contoh: 50")
            FormTextField(value = state.deskripsi, onValueChange = onDeskripsiChange, label = "Deskripsi (opsional)", singleLine = false, maxLines = 4)
            state.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan Produk", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}