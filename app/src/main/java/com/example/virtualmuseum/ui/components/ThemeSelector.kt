package com.example.virtualmuseum.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.theme.ClassicPrimary
import com.example.virtualmuseum.theme.DarkPrimary
import com.example.virtualmuseum.theme.DarkSurface
import com.example.virtualmuseum.theme.ModernPrimary
import com.example.virtualmuseum.theme.MuseumThemeMode

/**
 * SRP: Composable con responsabilidad única de permitir al usuario seleccionar un tema.
 */
@Composable
fun ThemeSelector(
    currentTheme: MuseumThemeMode,
    onThemeSelected: (MuseumThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Tema del Museo",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MuseumThemeMode.entries.forEach { theme ->
                val isSelected = theme == currentTheme
                val themeColor = when (theme) {
                    MuseumThemeMode.CLASSIC -> ClassicPrimary
                    MuseumThemeMode.DARK -> DarkPrimary
                    MuseumThemeMode.MODERN -> ModernPrimary
                }
                val bgColor = when (theme) {
                    MuseumThemeMode.DARK -> DarkSurface
                    else -> MaterialTheme.colorScheme.surface
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .then(
                            if (isSelected) {
                                Modifier.border(
                                    2.dp,
                                    MaterialTheme.colorScheme.primary,
                                    RoundedCornerShape(12.dp)
                                )
                            } else {
                                Modifier.border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                                    RoundedCornerShape(12.dp)
                                )
                            }
                        )
                        .background(bgColor)
                        .clickable { onThemeSelected(theme) }
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(themeColor)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = theme.displayName,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (theme == MuseumThemeMode.DARK) DarkPrimary
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
