package com.example.modularstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modularstore.navigation.AppNavigation
import com.example.modularstore.ui.theme.ModularStoreTheme
import com.example.modularstore.ui.viewmodel.StoreViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val storeViewModel: StoreViewModel = viewModel()
            val currentTheme by storeViewModel.themeMode.collectAsState()
            val currentBackground by storeViewModel.backgroundMode.collectAsState()
            val currentTypography by storeViewModel.typographyMode.collectAsState()

            ModularStoreTheme(
                themeMode = currentTheme,
                backgroundMode = currentBackground,
                typographyMode = currentTypography
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        storeViewModel = storeViewModel
                    )
                }
            }
        }
    }
}
