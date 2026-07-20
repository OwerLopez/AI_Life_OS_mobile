package com.example.virtualmuseum

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.virtualmuseum.theme.VirtualMuseumTheme
import com.example.virtualmuseum.ui.navigation.MuseumNavigation
import com.example.virtualmuseum.viewmodel.MuseumViewModel

/**
 * SRP: MainActivity con responsabilidad única de inicializar la aplicación.
 * Configura el tema y delega la navegación a MuseumNavigation.
 * State Hoisting: observa el tema desde el ViewModel y lo aplica globalmente.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val museumViewModel: MuseumViewModel = viewModel()
            val uiState by museumViewModel.uiState.collectAsState()

            VirtualMuseumTheme(themeMode = uiState.themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MuseumNavigation(viewModel = museumViewModel)
                }
            }
        }
    }
}
