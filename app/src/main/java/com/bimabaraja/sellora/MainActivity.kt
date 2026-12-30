package com.bimabaraja.sellora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.bimabaraja.sellora.data.local.TokenStore
import com.bimabaraja.sellora.ui.navigation.NavGraph
import com.bimabaraja.sellora.ui.theme.SelloraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Baca preferensi dark mode dari DataStore menggunakan sync function
            val application = applicationContext as SelloraApplication
            val tokenStore = TokenStore(application)
            val darkMode = tokenStore.getDarkModeSync()
            
            SelloraTheme(darkMode = darkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph()
                }
            }
        }
    }
}
