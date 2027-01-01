package com.bimabaraja.sellora.ui.file

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.TableView
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.local.FileStorage
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.util.Formatters

@Composable
fun FileRekapScreen(
    viewModel: FileRekapViewModel = viewModel(factory = FileRekapViewModel.Factory),
    onNavigateBack: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()
    RefreshOnResume { viewModel.loadFiles() }
    Scaffold(topBar = { SellTopBar(title = "File Rekap CSV", canNavigateBack = true, onNavigateBack = onNavigateBack) }) { padding ->
        when {
            state.isLoading -> LoadingState(Modifier.padding(padding))
            state.files.isEmpty() -> EmptyState(
                title = "Belum ada file rekap",
                description = "Ekspor rekap dari detail sesi live untuk membuat file CSV.",
                modifier = Modifier.padding(padding)
            )
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Column(Modifier.padding(bottom = 4.dp)) {
                        Text("Arsip Rekap", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("Pilih file untuk melihat isi CSV.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                items(state.files, key = { it.name }) { file ->
                    val isOpen = state.selectedFile == file.name
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, if (isOpen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(Modifier.size(46.dp), shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.TableView, null, tint = MaterialTheme.colorScheme.onPrimaryContainer) }
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(file.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Text(FileStorage.formatLastModified(file.lastModified), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                IconButton(onClick = { viewModel.openFile(file.name) }, modifier = Modifier.size(48.dp)) {
                                    Icon(Icons.Default.Visibility, contentDescription = if (isOpen) "Tutup pratinjau" else "Pratinjau ${file.name}")
                                }
                            }
                            if (isOpen && state.fileContent.isNotEmpty()) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Text("Pratinjau CSV", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.background,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(Modifier.horizontalScroll(rememberScrollState()).padding(10.dp)) {
                                        state.fileContent.forEach { row ->
                                            Row(Modifier.heightIn(min = 32.dp), verticalAlignment = Alignment.CenterVertically) {
                                                row.forEach { cell ->
                                                    Text(
                                                        text = cell.toLongOrNull()?.takeIf { cell.length >= 6 }?.let { Formatters.formatRupiah(it.toDouble()) } ?: cell,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        modifier = Modifier.widthIn(min = 120.dp).padding(end = 12.dp),
                                                        maxLines = 1,
                                                        softWrap = false,
                                                        overflow = TextOverflow.Ellipsis
                                                    )
                                                }
                                            }
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = .5f))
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
}
