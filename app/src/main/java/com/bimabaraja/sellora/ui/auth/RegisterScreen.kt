package com.bimabaraja.sellora.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bimabaraja.sellora.ui.components.FormTextField
import com.bimabaraja.sellora.ui.components.PrimaryButton

@Composable
fun RegisterScreen(
    onRegisterClick: (nama: String, email: String, pass: String) -> Unit = { _, _, _ -> },
    onNavigateToLogin: () -> Unit = {},
    isLoading: Boolean = false,
    errorMessage: String? = null
) {
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var namaError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()).imePadding().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onNavigateToLogin) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali ke Login") }
            Spacer(Modifier.width(4.dp))
            Text("Kembali ke Login", style = MaterialTheme.typography.bodyMedium)
        }
        Surface(
            shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.PersonAdd, null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("Buat akun Owner", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
                    Text("Mulai kelola bisnis live-selling Anda", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = .8f))
                }
            }
        }
        Surface(
            shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface,
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                if (!errorMessage.isNullOrEmpty()) Text(errorMessage, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                FormTextField(nama, { nama = it; namaError = null }, "Nama Lengkap", placeholder = "Nama pemilik bisnis", errorText = namaError)
                FormTextField(email, { email = it; emailError = null }, "Email", placeholder = "contoh@umkm.com", errorText = emailError)
                FormTextField(password, { password = it; passwordError = null }, "Password (min 8 karakter)", placeholder = "Masukkan password", isPassword = true, errorText = passwordError)
                FormTextField(confirmPassword, { confirmPassword = it; confirmPasswordError = null }, "Konfirmasi Password", placeholder = "Ulangi password", isPassword = true, errorText = confirmPasswordError)
                PrimaryButton(
                    text = "Daftar Akun", isLoading = isLoading, onClick = {
                        var invalid = false
                        if (nama.isBlank()) { namaError = "Nama lengkap tidak boleh kosong"; invalid = true }
                        if (email.isBlank()) { emailError = "Email tidak boleh kosong"; invalid = true }
                        if (password.length < 8) { passwordError = "Password minimal 8 karakter"; invalid = true }
                        if (confirmPassword != password) { confirmPasswordError = "Konfirmasi password tidak cocok"; invalid = true }
                        if (!invalid) onRegisterClick(nama, email, password)
                    }
                )
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Text("Sudah punya akun?", color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = onNavigateToLogin) { Text("Masuk") }
        }
    }
}
