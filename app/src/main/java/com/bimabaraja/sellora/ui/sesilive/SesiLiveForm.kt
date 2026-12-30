package com.bimabaraja.sellora.ui.sesilive

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SesiLiveForm(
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
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = state.judul,
            onValueChange = { onJudulChange(it) },
            label = { Text("Judul", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.tanggal,
            onValueChange = { onTanggalChange(it) },
            label = { Text("Tanggal", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.jamMulai,
            onValueChange = { onJamMulaiChange(it) },
            label = { Text("Jam Mulai", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.jamSelesai ?: "",
            onValueChange = { onJamSelesaiChange(it) },
            label = { Text("Jam Selesai", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.platform,
            onValueChange = { onPlatformChange(it) },
            label = { Text("Platform", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.catatan,
            onValueChange = { onCatatanChange(it) },
            label = { Text("Catatan", fontWeight = FontWeight.Bold) },
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = onSave) {
                Text("Simpan", fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onClose) {
                Text("Batal", fontWeight = FontWeight.Bold)
            }
        }
    }
}