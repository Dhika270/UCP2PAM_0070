package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ternakku.navigation.HostNavigasi
import com.example.ternakku.navigation.Rute
import com.example.ternakku.repositori.AplikasiTernak
import com.example.ternakku.ui.theme.TernakKuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as AplikasiTernak
        // Auto-login: jika token sudah ada, langsung ke Home
        val start = if (app.container.tokenManager.getToken() == null) Rute.LOGIN else Rute.HOME

        setContent {
            TernakKuTheme {
                HostNavigasi(startDestination = start)
            }
        }
    }
}