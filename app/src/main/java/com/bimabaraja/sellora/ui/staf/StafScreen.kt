package com.bimabaraja.sellora.ui.staf

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import com.bimabaraja.sellora.data.remote.dto.StafDto
import com.bimabaraja.sellora.ui.components.*

@Composable
fun StafScreen(
    currentUserId: Int? = null,
    onNavigateBack: () -> Unit = {},
    viewModel: StafViewModel = viewModel(factory = StafViewModel.factory(currentUserId))
) {
    val state by viewModel.uiState.collectAsState()
    RefreshOnResume { viewModel.fetchStaf(state.searchQuery) }
    var stafToDelete by remember { mutableStateOf<StafDto?>(null) }

    // Auto-hide message setelah 2,5 detik
    LaunchedEffect(state.message) {
        if (state.message != null) {
            delay(2500)
            viewModel.clearMessage()
        }
    }

    if (state.isFormVisible) {
        StafForm(
            state = state.form,
            onNamaChange = viewModel::onNamaChange,
            onEmailChange = viewModel::onEmailChange,
            onPasswordChange = viewModel::onPasswordChange,
            onSave = viewModel::onSave,
            onClose = viewModel::closeForm
        )
    } else {
        Scaffold(
            topBar = {
                SellTopBar(title = "Kelola Staf", canNavigateBack = true, onNavigateBack = onNavigateBack)
            },
            floatingActionButton = {
                FloatingActionButton(onClick = viewModel::openCreateForm) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Staf")
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari nama atau email staf...",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 16.dp))
                }
                when {
                    state.isLoading -> LoadingState(Modifier.weight(1f))
                    state.errorMessage != null -> ErrorState(
                        message = state.errorMessage ?: "Tidak dapat memuat staf",
                        onRetry = { viewModel.fetchStaf() },
                        modifier = Modifier.weight(1f)
                    )
                    state.isEmpty -> EmptyState(
                        title = "Belum ada staf",
                        description = "Tambahkan akun staf untuk membantu operasional toko.",
                        modifier = Modifier.weight(1f)
                    )
                    else -> LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(state.items, key = { it.id }) { staf ->
                            StafCard(
                                staf = staf,
                                onEdit = { viewModel.openEditForm(staf) },
                                onDelete = { stafToDelete = staf }
                            )
                        }
                    }
                }
            }
        }
    }

    val targetHapus = stafToDelete
    if (targetHapus != null && !state.isFormVisible) {
        ConfirmDialog(
            title = "Hapus Staf",
            message = "Yakin ingin menghapus staf ${targetHapus.nama}?",
            onConfirm = { viewModel.deleteStaf(targetHapus); stafToDelete = null },
            onDismiss = { stafToDelete = null }
        )
    }
}

@Composable
private fun StafCard(staf: StafDto, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(Modifier.size(52.dp), shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Box(contentAlignment = Alignment.Center) { Text(staf.nama.take(1).uppercase(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) }
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(staf.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 2)
                    Text(staf.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onEdit, modifier = Modifier.heightIn(min = 48.dp)) { Icon(Icons.Default.Edit, null); Spacer(Modifier.width(6.dp)); Text("Ubah") }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = onDelete, modifier = Modifier.heightIn(min = 48.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)) { Icon(Icons.Default.Delete, null); Spacer(Modifier.width(6.dp)); Text("Hapus") }
            }
        }
    }
}

@Composable
private fun StafForm(
    state: StafFormState,
    onNamaChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    Scaffold(topBar = {
        SellTopBar(
            title = if (state.id == null) "Tambah Staf" else "Ubah Staf",
            canNavigateBack = true,
            onNavigateBack = onClose
        )
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).imePadding().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FormTextField(value = state.nama, onValueChange = onNamaChange, label = "Nama",
                errorText = state.namaError, placeholder = "Nama staf")
            FormTextField(value = state.email, onValueChange = onEmailChange, label = "Email",
                errorText = state.emailError, placeholder = "staf@tokopedia.com")
            FormTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                label = if (state.id == null) "Password Awal" else "Password Baru (opsional)",
                errorText = state.passwordError,
                placeholder = "Minimal 8 karakter",
                isPassword = true
            )
            Spacer(Modifier.weight(1f))
            PrimaryButton(text = "Simpan Staf", onClick = onSave, enabled = !state.isSaving, isLoading = state.isSaving)
        }
    }
}