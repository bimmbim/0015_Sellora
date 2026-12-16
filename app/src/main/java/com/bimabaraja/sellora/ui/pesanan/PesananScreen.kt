package com.bimabaraja.sellora.ui.pesanan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.remote.dto.PesananDto
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.util.Formatters
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PesananScreen(
    viewModel: PesananViewModel = viewModel(factory = PesananViewModel.Factory),
    userRole: String = "owner"
) {
    val state by viewModel.uiState.collectAsState()
    var pesananToDelete by remember { mutableStateOf<PesananDto?>(null) }
    var statusDialogFor by remember { mutableStateOf<PesananDto?>(null) }

    LaunchedEffect(state.message) {
        if (state.message != null) {
            delay(2500)
            viewModel.clearMessage()
        }
    }

    if (pesananToDelete != null) {
        ConfirmDialog(
            title = "Hapus Pesanan",
            message = "Yakin ingin menghapus pesanan ${pesananToDelete?.namaPembeli}?",
            onConfirm = { pesananToDelete?.let(viewModel::deletePesanan); pesananToDelete = null },
            onDismiss = { pesananToDelete = null }
        )
    }

    if (statusDialogFor != null) {
        AlertDialog(
            onDismissRequest = { statusDialogFor = null },
            title = { Text("Ubah Status Pesanan", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    listOf("Baru", "Dikemas", "Dikirim", "Selesai", "Batal").forEach { status ->
                        TextButton(onClick = {
                            statusDialogFor?.let { viewModel.onQuickStatusChange(it, status) }
                            statusDialogFor = null
                        }) { Text(status) }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { statusDialogFor = null }) { Text("Tutup") } }
        )
    }

    if (state.isFormVisible) {
        PesananForm(
            state = state.form,
            sesiList = state.sesiList,
            produkList = state.produkList,
            onSesiLiveChange = { viewModel.onSesiLiveChange(it.id) },
            onProdukChange = { viewModel.onProdukChange(it.id) },
            onNamaPembeliChange = viewModel::onNamaPembeliChange,
            onJumlahChange = { viewModel.onJumlahChange(it.toIntOrNull() ?: 1) },
            onCatatanChange = viewModel::onCatatanChange,
            onStatusPembayaranChange = viewModel::onStatusPembayaranChange,
            onStatusPesananChange = viewModel::onStatusPesananChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            topBar = {
                SellTopBar(title = "Pesanan", actions = {
                    IconButton(onClick = viewModel::openCreateForm) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah Pesanan")
                    }
                })
            },
            floatingActionButton = {
                FloatingActionButton(onClick = viewModel::openCreateForm) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Pesanan")
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari nama pembeli",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                FilterChipRow(
                    options = listOf("Semua", "Baru", "Dikemas", "Dikirim", "Selesai", "Batal"),
                    selectedOption = state.statusPesananFilter ?: "Semua",
                    onOptionSelected = { viewModel.onStatusPesananFilterChange(if (it == "Semua") null else it) }
                )
                FilterChipRow(
                    options = listOf("Semua", "Belum Dibayar", "Dibayar"),
                    selectedOption = state.statusPembayaranFilter ?: "Semua",
                    onOptionSelected = { viewModel.onStatusPembayaranFilterChange(if (it == "Semua") null else it) }
                )
                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 16.dp))
                }
                when {
                    state.isLoading -> LoadingState(Modifier.weight(1f))
                    state.errorMessage != null -> ErrorState(
                        message = state.errorMessage ?: "Tidak dapat memuat pesanan",
                        onRetry = { viewModel.fetchPesanan() },
                        modifier = Modifier.weight(1f)
                    )
                    state.isEmpty -> EmptyState(
                        title = "Belum ada pesanan",
                        description = "Tambahkan pesanan dari sesi live yang tersedia.",
                        modifier = Modifier.weight(1f)
                    )
                    else -> LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(state.items, key = { it.id }) { pesanan ->
                            Row(verticalAlignment = Alignment.Top) {
                                OrderCard(
                                    buyerName = pesanan.namaPembeli,
                                    productName = pesanan.produkNama,
                                    quantity = pesanan.jumlah,
                                    totalPrice = pesanan.totalHarga.toDouble(),
                                    paymentStatus = pesanan.statusPembayaran,
                                    orderStatus = pesanan.statusPesanan,
                                    sessionTitle = pesanan.sesiJudul,
                                    onQuickPaymentToggle = {
                                        val baru = if (pesanan.statusPembayaran == "Dibayar") "Belum Dibayar" else "Dibayar"
                                        viewModel.onQuickPaymentChange(pesanan, baru)
                                    },
                                    onQuickStatusChange = { statusDialogFor = pesanan },
                                    onClick = { viewModel.openEditForm(pesanan) },
                                    modifier = Modifier.weight(1f)
                                )
                                if (userRole == "owner") {
                                    IconButton(onClick = { pesananToDelete = pesanan }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Hapus pesanan", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LabeledDropdown(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    enabled: Boolean = true,
    placeholder: String = "Pilih $label"
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = it }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = { onSelect(option); expanded = false }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PesananForm(
    state: PesananFormState,
    sesiList: List<SesiLiveDto>,
    produkList: List<ProdukDto>,
    onSesiLiveChange: (SesiLiveDto) -> Unit,
    onProdukChange: (ProdukDto) -> Unit,
    onNamaPembeliChange: (String) -> Unit,
    onJumlahChange: (String) -> Unit,
    onCatatanChange: (String) -> Unit,
    onStatusPembayaranChange: (String) -> Unit,
    onStatusPesananChange: (String) -> Unit,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    val isEdit = state.id != null
    Scaffold(
        topBar = {
            SellTopBar(
                title = if (isEdit) "Ubah Pesanan" else "Tambah Pesanan",
                canNavigateBack = true,
                onNavigateBack = onClose
            )
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val sesiTerpilih = sesiList.find { it.id == state.sesiLiveId }
            LabeledDropdown(
                label = "Sesi Live",
                options = sesiList.map { "${it.judul} (${it.tanggal})" },
                selected = sesiTerpilih?.let { "${it.judul} (${it.tanggal})" } ?: "",
                onSelect = { pilihan ->
                    sesiList.find { "${it.judul} (${it.tanggal})" == pilihan }?.let(onSesiLiveChange)
                },
                enabled = !isEdit
            )

            val produkTerpilih = produkList.find { it.id == state.produkId } ?: state.produk
            LabeledDropdown(
                label = "Produk",
                options = produkList.map { it.nama },
                selected = produkTerpilih?.nama ?: "",
                onSelect = { pilihan ->
                    produkList.find { it.nama == pilihan }?.let(onProdukChange)
                },
                enabled = !isEdit
            )

            FormTextField(
                value = state.namaPembeli,
                onValueChange = onNamaPembeliChange,
                label = "Nama Pembeli",
                errorText = state.namaError,
                placeholder = "Nama pembeli",
                singleLine = true
            )
            FormTextField(
                value = state.jumlah.toString(),
                onValueChange = onJumlahChange,
                label = "Jumlah",
                errorText = state.jumlahError,
                placeholder = "Minimal 1",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            if (produkTerpilih != null) {
                Text(
                    "Stok tersedia: ${produkTerpilih.stok}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                "Total harga: ${Formatters.formatRupiah(state.totalHarga)}",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            if (isEdit) {
                LabeledDropdown(
                    label = "Status Pembayaran",
                    options = listOf("Belum Dibayar", "Dibayar"),
                    selected = state.statusPembayaran,
                    onSelect = onStatusPembayaranChange
                )
                LabeledDropdown(
                    label = "Status Pesanan",
                    options = listOf("Baru", "Dikemas", "Dikirim", "Selesai", "Batal"),
                    selected = state.statusPesanan,
                    onSelect = onStatusPesananChange
                )
            }

            FormTextField(
                value = state.catatan,
                onValueChange = onCatatanChange,
                label = "Catatan (opsional)",
                placeholder = "Catatan pembeli",
                singleLine = false,
                maxLines = 3
            )
            state.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan Pesanan", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}