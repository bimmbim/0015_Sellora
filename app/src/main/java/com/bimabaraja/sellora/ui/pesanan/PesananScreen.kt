package com.bimabaraja.sellora.ui.pesanan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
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
    RefreshOnResume { viewModel.fetchPesanan() }
    var pesananToDelete by remember { mutableStateOf<PesananDto?>(null) }
    var statusDialogFor by remember { mutableStateOf<PesananDto?>(null) }
    var filterDialogVisible by remember { mutableStateOf(false) }
    var paymentDialogFor by remember { mutableStateOf<PesananDto?>(null) }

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

    if (filterDialogVisible) {
        AlertDialog(
            onDismissRequest = { filterDialogVisible = false },
            title = { Text("Filter Pesanan") },
            text = {
                Column {
                    Text("Status", style = MaterialTheme.typography.labelLarge)
                    listOf("Semua", "Baru", "Dikemas", "Dikirim", "Selesai", "Batal").forEach { option ->
                        TextButton(onClick = { viewModel.onStatusPesananFilterChange(option.takeUnless { it == "Semua" }); filterDialogVisible = false }) { Text(option) }
                    }
                    Text("Pembayaran", style = MaterialTheme.typography.labelLarge)
                    listOf("Semua", "Belum Dibayar", "Dibayar").forEach { option ->
                        TextButton(onClick = { viewModel.onStatusPembayaranFilterChange(option.takeUnless { it == "Semua" }); filterDialogVisible = false }) { Text(option) }
                    }
                }
            },
            confirmButton = {}
        )
    }

    if (paymentDialogFor != null) {
        AlertDialog(
            onDismissRequest = { paymentDialogFor = null },
            title = { Text("Ubah Status Pembayaran", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    listOf("Belum Dibayar", "Dibayar").forEach { status ->
                        TextButton(onClick = {
                            paymentDialogFor?.let { viewModel.onQuickPaymentChange(it, status) }
                            paymentDialogFor = null
                        }) { Text(status) }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { paymentDialogFor = null }) { Text("Tutup") } }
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
            topBar = { SellTopBar(title = "Pesanan") },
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
                            PesananOrderCard(
                                buyerName = pesanan.namaPembeli,
                                productName = pesanan.produkNama,
                                quantity = pesanan.jumlah,
                                totalPrice = pesanan.totalHarga.toDouble(),
                                paymentStatus = pesanan.statusPembayaran,
                                orderStatus = pesanan.statusPesanan,
                                sessionTitle = pesanan.sesiJudul,
                                onQuickPaymentToggle = if (pesanan.statusPesanan == "Batal") null else { { paymentDialogFor = pesanan } },
                                onQuickStatusChange = if (pesanan.statusPesanan == "Batal") null else { { statusDialogFor = pesanan } },
                                onEdit = if (pesanan.statusPesanan == "Batal") null else { { viewModel.openEditForm(pesanan) } },
                                onDelete = if (userRole == "owner") { { pesananToDelete = pesanan } } else null
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PesananOrderCard(
    buyerName: String,
    productName: String,
    quantity: Int,
    totalPrice: Double,
    paymentStatus: String,
    orderStatus: String,
    sessionTitle: String?,
    onQuickPaymentToggle: (() -> Unit)?,
    onQuickStatusChange: (() -> Unit)?,
    onEdit: (() -> Unit)?,
    onDelete: (() -> Unit)?
) {
    val cancelled = orderStatus == "Batal"
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.Top, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.weight(1f)) {
                    Text("PEMBELI", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(buyerName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 2)
                    sessionTitle?.takeIf { it.isNotBlank() }?.let {
                        Text("Sesi: $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    onEdit?.let { IconButton(onClick = it, modifier = Modifier.size(48.dp)) { Icon(Icons.Default.Edit, "Ubah pesanan") } }
                    onDelete?.let { IconButton(onClick = it, modifier = Modifier.size(48.dp)) { Icon(Icons.Default.Delete, "Hapus pesanan", tint = MaterialTheme.colorScheme.error) } }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.weight(1f)) {
                    Text(productName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, maxLines = 2)
                    Text("${quantity} item", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("TOTAL", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(Formatters.formatRupiah(totalPrice), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusChip(paymentStatus, Modifier.weight(1f))
                StatusChip(orderStatus, Modifier.weight(1f))
            }
            if (!cancelled && (onQuickPaymentToggle != null || onQuickStatusChange != null)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    onQuickPaymentToggle?.let { OutlinedButton(onClick = it, modifier = Modifier.weight(1f)) { Text("Ubah Bayar", maxLines = 1) } }
                    onQuickStatusChange?.let { OutlinedButton(onClick = it, modifier = Modifier.weight(1f)) { Text("Ubah Status", maxLines = 1) } }
                }
            }
        }
    }
}

private data class DropdownOption(val id: String, val label: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LabeledDropdown(
    label: String,
    options: List<DropdownOption>,
    selectedId: String?,
    onSelect: (DropdownOption) -> Unit,
    enabled: Boolean = true,
    placeholder: String = "Pilih $label"
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = it }
    ) {
        OutlinedTextField(
            value = options.firstOrNull { it.id == selectedId }?.label ?: "",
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
                    text = { Text(option.label) },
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
            Modifier.fillMaxSize().padding(padding).imePadding().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val sesiTerpilih = sesiList.find { it.id == state.sesiLiveId }
            LabeledDropdown(
                label = "Sesi Live",
                options = sesiList.map { DropdownOption(it.id.toString(), "${it.judul} (${it.tanggal})") },
                selectedId = state.sesiLiveId?.toString(),
                onSelect = { pilihan ->
                    sesiList.find { it.id.toString() == pilihan.id }?.let(onSesiLiveChange)
                },
                enabled = !isEdit
            )

            val produkTerpilih = produkList.find { it.id == state.produkId } ?: state.produk
            LabeledDropdown(
                label = "Produk",
                options = produkList.map { DropdownOption(it.id.toString(), it.nama) },
                selectedId = state.produkId?.toString(),
                onSelect = { pilihan ->
                    produkList.find { it.id.toString() == pilihan.id }?.let(onProdukChange)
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
                    options = listOf("Belum Dibayar", "Dibayar").map { DropdownOption(it, it) },
                    selectedId = state.statusPembayaran,
                    onSelect = { onStatusPembayaranChange(it.id) }
                )
                LabeledDropdown(
                    label = "Status Pesanan",
                    options = listOf("Baru", "Dikemas", "Dikirim", "Selesai", "Batal").map { DropdownOption(it, it) },
                    selectedId = state.statusPesanan,
                    onSelect = { onStatusPesananChange(it.id) }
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









