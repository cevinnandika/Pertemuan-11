package com.example.catatankuliah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.catatankuliah.ui.CatatanScreen
import com.example.catatankuliah.ui.theme.CatatanKuliahTheme

/**
 * Activity hanya memasang tema dan layar.
 * Activity tidak membuka database dan tidak menyimpan daftar catatan.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CatatanKuliahTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatatanScreen()
                }
            }
        }
    }
}