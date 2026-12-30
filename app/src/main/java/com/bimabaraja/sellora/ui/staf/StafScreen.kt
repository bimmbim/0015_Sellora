package com.bimabaraja.sellora.ui.staf

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
    viewModel: StafViewModel = viewModel(factory = StafViewModel.factory(currentUserId))
) {
    val state by viewModel.uiState.collectAsState()
    var stafToDelete by remember { mutableStateOf<StafDto?>(null) }

    // Auto-hide message setelah 2,5 detik
    LaunchedEffect(state.message) {
        if (state.message != null) {
            delay(2500)
            viewModel.clearMessage()
        }
    }

    // Tampilkan undo snackbar jika ada
    val undoSnackbar by state.undoSnackbar.collectAsState()
    LaunchedEffect(undoSnackbar.showUndo) {
        if (undoSnackbar.showUndo) {
            delay(3000)
            viewModel.undoSnackbar = UndoSnackbarState(showUndo = false, action = null)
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
                SellTopBar(title = "Kelola Staf", actions = {
                    IconButton(onClick = viewModel::openCreateForm) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah Staf")
                    }
                })
            },
            floatingActionButton = {
                FloatingActionButton(onClick = viewModel::openCreateForm) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Staf")
                }
            }
        ) { padding ->
            SnackbarHost(state = snackbarHostState, modifier = Modifier.fillMaxSize()) {
                // Tampilkan undo snackbar setelah penghapusan staf
                when (state.undoSnackbar.showUndo) {
                    true -> {
                        snackbarHostState.showSnackbar(
                            message = "Staf berhasil dihapus",
                            actionLabel = "Undo",
                            actionOnClick = {
                                viewModel.undoSnackbar = UndoSnackbarState(showUndo = false, action = null)
                                viewModel.fetchStaf()
                            }
                        )
                    }
                }
            }
            Column(Modifier.fillMaxSize().padding(padding)) {
                SearchBar(
                    query = state.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange,
                    placeholder = "Cari nama atau email staf...",
                    trailingIcon = {
                        if (state.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.clearSearchQuery() }) {
                                Icon(Icons.Default.Clear, contentDescription = "Bersihkan pencarian")
                            }
                        }
                    },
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
    // Nike: 16dp radius = AGENTS.md guideline; subtle elevasi halus
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(staf.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(staf.email, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Ubah staf") }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Hapus staf", tint = MaterialTheme.colorScheme.error)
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
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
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