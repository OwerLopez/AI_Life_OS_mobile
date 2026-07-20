package com.example.modularstore.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.modularstore.ui.theme.AppBackgroundMode
import com.example.modularstore.ui.theme.AppThemeMode
import com.example.modularstore.ui.theme.AppTypographyMode

/**
 * Selector de Estilos.
 * Diseño minimalista y elegante sin fondos opacos.
 * Permite personalizar color principal, fondo y tipografía independientemente.
 */
@Composable
fun ThemeSelector(
    currentTheme: AppThemeMode,
    currentBackground: AppBackgroundMode,
    currentTypography: AppTypographyMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    onBackgroundSelected: (AppBackgroundMode) -> Unit,
    onTypographySelected: (AppTypographyMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Text(
            text = "Personalizar Estilo",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Fila 1: Colores Principales
        Text(
            text = "Color Principal",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppThemeMode.values().forEach { mode ->
                val isSelected = currentTheme == mode
                
                val buttonColors = if (isSelected) {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                AppButton(
                    text = when (mode) {
                        AppThemeMode.BLUE -> "Blue"
                        AppThemeMode.GREEN -> "Green"
                        AppThemeMode.PURPLE -> "Purple"
                        AppThemeMode.PREMIUM -> "Premium"
                    },
                    onClick = { onThemeSelected(mode) },
                    colors = buttonColors,
                    modifier = Modifier.height(36.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))

        // Fila 2: Fondo
        Text(
            text = "Fondo de Pantalla",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppBackgroundMode.values().forEach { mode ->
                val isSelected = currentBackground == mode
                
                val buttonColors = if (isSelected) {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                AppButton(
                    text = when (mode) {
                        AppBackgroundMode.LIGHT -> "Claro"
                        AppBackgroundMode.DARK -> "Oscuro"
                        AppBackgroundMode.PREMIUM -> "Premium Oscuro"
                    },
                    onClick = { onBackgroundSelected(mode) },
                    colors = buttonColors,
                    modifier = Modifier.height(36.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Fila 3: Tipografia
        Text(
            text = "Tipografía",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTypographyMode.values().forEach { mode ->
                val isSelected = currentTypography == mode
                
                val buttonColors = if (isSelected) {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                AppButton(
                    text = when (mode) {
                        AppTypographyMode.MODERN -> "Moderna (Sans-Serif)"
                        AppTypographyMode.CLASSIC -> "Clásica (Serif)"
                    },
                    onClick = { onTypographySelected(mode) },
                    colors = buttonColors,
                    modifier = Modifier.height(36.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
    }
}
