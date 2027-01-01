package com.bimabaraja.sellora.ui.sesilive

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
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
    var dateOpen by remember { mutableStateOf(false) }
    var timeTarget by remember { mutableStateOf<String?>(null) }
    var platformOpen by remember { mutableStateOf(false) }
    var statusOpen by remember { mutableStateOf(false) }
    val datePicker = rememberDatePickerState(
        initialSelectedDateMillis = runCatching {
            LocalDate.parse(state.tanggal).atStartOfDay(ZoneId.of("UTC")).toInstant().toEpochMilli()
        }.getOrNull()
    )

    Column(Modifier.fillMaxWidth().imePadding().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onClick = onClose) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali") }
            Text(if (state.id == null) "Tambah Sesi Live" else "Ubah Sesi Live", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
        OutlinedTextField(value = state.judul, onValueChange = onJudulChange, label = { Text("Judul", fontWeight = FontWeight.Bold) }, modifier = Modifier.fillMaxWidth(), isError = state.judulError != null)
        OutlinedTextField(
            value = state.tanggal, onValueChange = {}, readOnly = true,
            label = { Text("Tanggal", fontWeight = FontWeight.Bold) }, placeholder = { Text("Pilih tanggal") },
            modifier = Modifier.fillMaxWidth().clickable { dateOpen = true }, isError = state.tanggalError != null, trailingIcon = { Icon(Icons.Default.CalendarMonth, "Pilih tanggal") }
        )
        OutlinedTextField(
            value = state.jamMulai, onValueChange = {}, readOnly = true,
            label = { Text("Jam Mulai", fontWeight = FontWeight.Bold) }, placeholder = { Text("Pilih jam") },
            modifier = Modifier.fillMaxWidth().clickable { timeTarget = "mulai" }, isError = state.jamMulaiError != null, trailingIcon = { Icon(Icons.Default.Schedule, "Pilih jam mulai") }
        )
        OutlinedTextField(
            value = state.jamSelesai ?: "", onValueChange = {}, readOnly = true,
            label = { Text("Jam Selesai", fontWeight = FontWeight.Bold) }, placeholder = { Text("Opsional") },
            modifier = Modifier.fillMaxWidth().clickable { timeTarget = "selesai" }, isError = state.jamSelesaiError != null, trailingIcon = { Icon(Icons.Default.Schedule, "Pilih jam selesai") }
        )
        Box {
            OutlinedTextField(value = state.platform, onValueChange = {}, readOnly = true, label = { Text("Platform", fontWeight = FontWeight.Bold) }, modifier = Modifier.fillMaxWidth().clickable { platformOpen = true }, trailingIcon = { Icon(Icons.Default.ArrowDropDown, "Pilih platform") })
            DropdownMenu(platformOpen, { platformOpen = false }) {
                listOf("TikTok", "Shopee").forEach { value -> DropdownMenuItem(text = { Text(value) }, onClick = { onPlatformChange(value); platformOpen = false }) }
            }
        }
        Box {
            OutlinedTextField(value = state.status, onValueChange = {}, readOnly = true, label = { Text("Status", fontWeight = FontWeight.Bold) }, modifier = Modifier.fillMaxWidth().clickable { statusOpen = true }, trailingIcon = { Icon(Icons.Default.ArrowDropDown, "Pilih status") })
            DropdownMenu(statusOpen, { statusOpen = false }) {
                listOf("Direncanakan", "Berlangsung", "Selesai").forEach { value -> DropdownMenuItem(text = { Text(value) }, onClick = { onStatusChange(value); statusOpen = false }) }
            }
        }
        OutlinedTextField(value = state.catatan, onValueChange = onCatatanChange, label = { Text("Catatan", fontWeight = FontWeight.Bold) }, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = onSave) { Text("Simpan", fontWeight = FontWeight.Bold) }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = onClose) { Text("Batal") }
        }
    }

    if (dateOpen) {
        DatePickerDialog(onDismissRequest = { dateOpen = false }, confirmButton = { TextButton(onClick = { datePicker.selectedDateMillis?.let { onTanggalChange(Instant.ofEpochMilli(it).atZone(ZoneId.of("UTC")).toLocalDate().format(DateTimeFormatter.ISO_LOCAL_DATE)) }; dateOpen = false }) { Text("OK") } }, dismissButton = { TextButton(onClick = { dateOpen = false }) { Text("Batal") } }) { DatePicker(state = datePicker) }
    }
    if (timeTarget != null) {
        val current = runCatching { LocalTime.parse(if (timeTarget == "mulai") state.jamMulai else state.jamSelesai ?: "") }.getOrNull() ?: LocalTime.NOON
        val picker = rememberTimePickerState(current.hour, current.minute, is24Hour = true)
        AlertDialog(onDismissRequest = { timeTarget = null }, confirmButton = { TextButton(onClick = { val value = "%02d:%02d".format(picker.hour, picker.minute); if (timeTarget == "mulai") onJamMulaiChange(value) else onJamSelesaiChange(value); timeTarget = null }) { Text("OK") } }, dismissButton = { TextButton(onClick = { timeTarget = null }) { Text("Batal") } }, text = { TimePicker(state = picker) })
    }
}

