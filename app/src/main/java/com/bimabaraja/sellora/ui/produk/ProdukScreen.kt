package com.bimabaraja.sellora.ui.produk

import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import coil.compose.AsyncImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.remote.dto.KategoriDto
import com.bimabaraja.sellora.ui.kategori.KategoriViewModel
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.ui.theme.*
import com.bimabaraja.sellora.util.Constants

@Composable
fun ProdukScreen(
    userRole: String = "owner",
    onNavigateToForm: (Int?) -> Unit = {},
    onNavigateToDetail: (Int) -> Unit = {}
) {
    val navController = rememberNavController()
    val viewModel: ProdukViewModel = viewModel(factory = ProdukViewModel.Factory)
    val kategoriViewModel: KategoriViewModel = viewModel(factory = KategoriViewModel.Factory)
    val state by viewModel.uiState.collectAsState()
    val kategoriState by kategoriViewModel.uiState.collectAsState()
    RefreshOnResume { viewModel.fetchProduk() }
    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> uri?.let(viewModel::onPhotoSelected) }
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
            categories = kategoriState.items,
            onPickPhoto = { photoPicker.launch("image/*") },
            onDeskripsiChange = viewModel::onDeskripsiChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            floatingActionButton = {
                if (userRole == "owner") FloatingActionButton(onClick = viewModel::openCreateForm) { Icon(Icons.Default.Add, contentDescription = "Tambah Produk") }
            },
            topBar = {
                if (userRole == "owner") {
                    SellTopBar(
                        title = "Katalog Produk",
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
                    else -> LazyVerticalGrid(columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.items, key = { it.id }) { produk ->
                            ProdukCard(
                                produk = produk,
                                userRole = userRole,
                                onEdit = { viewModel.openEditForm(produk) },
                                onDelete = { produkToDelete = produk },
                                onNavigateToDetail = { detailId ->
                                    navController.navigate("produk_detail/${detailId}") {
                                        popUpTo("produk") { inclusive = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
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
    onDelete: () -> Unit,
    onNavigateToDetail: (Int) -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNavigateToDetail(produk.id) }
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (!produk.foto.isNullOrBlank()) {
                    AsyncImage(
                        model = if (produk.foto.startsWith("http")) produk.foto else Constants.API_ORIGIN + produk.foto,
                        contentDescription = produk.nama,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                    )
                } else {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Image,
                                contentDescription = produk.nama,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                            )
                        }
                    }
                }
            }
            Text(
                text = produk.nama,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = com.bimabaraja.sellora.util.Formatters.formatRupiah(produk.harga),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(6.dp))
                Surface(
                    color = if (produk.stok > 0) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "${produk.stok} stok",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (produk.stok > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onErrorContainer,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }
            }
            if (userRole == "owner") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    IconButton(onClick = onEdit, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                        Icon(Icons.Default.Edit, contentDescription = "Ubah")
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProdukForm(
    state: ProdukFormState,
    categories: List<KategoriDto>,
    onPickPhoto: () -> Unit,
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
            Modifier.fillMaxSize().padding(padding).imePadding().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            var categoryExpanded by remember { mutableStateOf(false) }
            FormTextField(value = state.nama, onValueChange = onNamaChange, label = "Nama produk", errorText = state.namaError, placeholder = "Contoh: Beras Premium")
            val preview = state.photoUri ?: state.existingPhoto?.let { if (it.startsWith("http")) it else Constants.API_ORIGIN + it }
             Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceVariant, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth().height(190.dp)) {
                 if (preview != null) AsyncImage(model = preview, contentDescription = "Pratinjau foto", modifier = Modifier.fillMaxSize(), contentScale = androidx.compose.ui.layout.ContentScale.Crop)
                 else Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) { Text("Belum ada foto produk", style = MaterialTheme.typography.bodySmall) }
             }
             OutlinedButton(onClick = onPickPhoto, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Icon(Icons.Default.Image, null); Spacer(Modifier.width(8.dp)); Text(if (preview == null) "Pilih Foto Produk" else "Ganti Foto Produk") }
            Box {
                FormTextField(value = categories.firstOrNull { it.id == state.kategoriId }?.namaKategori ?: "", onValueChange = {}, label = "Kategori", errorText = state.kategoriError, placeholder = "Pilih kategori", readOnly = true)
                Spacer(Modifier.matchParentSize().clickable { categoryExpanded = true })
                DropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                    categories.forEach { category ->
                        DropdownMenuItem(text = { Text(category.namaKategori) }, onClick = { onKategoriChange(category.id); categoryExpanded = false })
                    }
                }
            }
            FormTextField(value = state.harga.toString().takeIf { it != "0" } ?: "", onValueChange = { onHargaChange(it.filter(Char::isDigit).toLongOrNull()?.coerceAtMost(Int.MAX_VALUE.toLong())?.toInt() ?: 0) }, label = "Harga (Rp)", errorText = state.hargaError, placeholder = "Contoh: 15000", keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
            FormTextField(value = state.stok.toString().takeIf { it != "0" } ?: "", onValueChange = { onStokChange(it.filter(Char::isDigit).toLongOrNull()?.coerceAtMost(Int.MAX_VALUE.toLong())?.toInt() ?: 0) }, label = "Stok", errorText = state.stokError, placeholder = "Contoh: 50", keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
            FormTextField(value = state.deskripsi, onValueChange = onDeskripsiChange, label = "Deskripsi (opsional)", singleLine = false, maxLines = 4)
            state.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan Produk", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}



