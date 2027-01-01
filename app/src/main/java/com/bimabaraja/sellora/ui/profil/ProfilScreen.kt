package com.bimabaraja.sellora.ui.profil

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bimabaraja.sellora.data.remote.dto.UserDto
import com.bimabaraja.sellora.ui.components.ConfirmDialog
import com.bimabaraja.sellora.ui.components.SellTopBar
import com.bimabaraja.sellora.ui.components.StatusChip
import com.bimabaraja.sellora.ui.navigation.UserRole

@Composable
fun ProfilScreen(
    currentUser: UserDto? = null,
    userRole: UserRole = UserRole.OWNER,
    onNavigateToKategori: () -> Unit = {},
    onNavigateToStaf: () -> Unit = {},
    onNavigateToFileRekap: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    var showLogoutDialog by remember { mutableStateOf(false) }
    if (showLogoutDialog) ConfirmDialog(
        title = "Keluar dari Akun", message = "Apakah Anda yakin ingin keluar dari aplikasi Sellora?",
        confirmText = "Keluar", dismissText = "Batal", isDestructive = true,
        onConfirm = onLogoutClick, onDismiss = { showLogoutDialog = false }
    )
    Scaffold(topBar = { SellTopBar(title = "Profil Saya") }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.primary, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    val initials = currentUser?.nama?.trim()?.split(" ")?.take(2)?.mapNotNull { it.firstOrNull() }?.joinToString("") ?: "S"
                    Box(Modifier.size(64.dp).clip(CircleShape).background(MaterialTheme.colorScheme.onPrimary.copy(alpha = .15f)), contentAlignment = Alignment.Center) {
                        Text(initials.uppercase(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                    }
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(currentUser?.nama ?: "Pengguna Sellora", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                        Text(currentUser?.email ?: "email@umkm.com", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = .8f))
                        Spacer(Modifier.height(8.dp)); StatusChip(if (userRole == UserRole.OWNER) "Owner (Pemilik)" else "Staf (Karyawan)")
                    }
                }
            }
            if (userRole == UserRole.OWNER) {
                Text("Kelola Toko & Data", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ProfilMenuItem("Kelola Staf", "Tambah dan kelola akun karyawan", Icons.Default.People, onNavigateToStaf)
                    ProfilMenuItem("Kategori", "Kelola daftar kategori", Icons.Default.Category, onNavigateToKategori)
                    ProfilMenuItem("File Rekap CSV", "Buka dan pratinjau file rekap ekspor", Icons.Default.Description, onNavigateToFileRekap)
                }
            }
            OutlinedButton(
                onClick = { showLogoutDialog = true },
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) { Icon(Icons.Default.Logout, null); Spacer(Modifier.width(8.dp)); Text("Keluar dari Akun") }
        }
    }
}

@Composable
private fun ProfilMenuItem(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, "Buka", modifier = Modifier.size(18.dp))
        }
    }
}
