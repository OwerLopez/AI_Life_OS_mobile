package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.ui.components.CustomCard
import com.example.virtualmuseum.ui.components.FavoriteButton
import com.example.virtualmuseum.ui.components.InfoRow
import com.example.virtualmuseum.ui.components.MuseumToolbar
import com.example.virtualmuseum.ui.components.getCategoryColor
import com.example.virtualmuseum.ui.components.iconVector

/**
 * SRP: Pantalla de detalle con responsabilidad única de mostrar información completa de una pieza.
 * Usa composables reutilizables: CustomCard (OCP), InfoRow (SRP), FavoriteButton (SRP).
 */
@Composable
fun DetailScreen(
    exhibit: Exhibit?,
    isFavorite: Boolean,
    onFavoriteToggle: () -> Unit,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (exhibit == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Pieza no encontrada",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return
    }

    val categoryColor = getCategoryColor(exhibit.category)

    Scaffold(
        topBar = {
            MuseumToolbar(
                title = exhibit.name,
                showBackButton = true,
                onBackClick = onBackClick,
                actions = {
                    FavoriteButton(
                        isFavorite = isFavorite,
                        onToggle = onFavoriteToggle
                    )
                    IconButton(onClick = onShareClick) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Compartir"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Imagen inmersiva sin padding superior
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
            ) {
                Image(
                    painter = painterResource(id = exhibit.imageResId),
                    contentDescription = exhibit.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                
                // Gradiente en la parte inferior de la imagen
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background),
                                startY = 300f
                            )
                        )
                )

                // Botón de atrás personalizado si no usáramos Toolbar, pero lo mantendremos en Toolbar
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                // Badge de categoría
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(categoryColor.copy(alpha = 0.1f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = exhibit.category.iconVector,
                        contentDescription = null,
                        tint = categoryColor,
                        modifier = Modifier
                            .size(14.dp)
                            .align(Alignment.CenterStart)
                    )
                    Text(
                        text = exhibit.category.displayName.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = categoryColor,
                        modifier = Modifier.padding(start = 20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Nombre de la pieza
                Text(
                    text = exhibit.name,
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Fecha histórica
                Text(
                    text = exhibit.historicalDate,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Descripción - usando CustomCard (OCP)
                CustomCard {
                    Text(
                        text = "Descripción",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = exhibit.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 28.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Información adicional - usando CustomCard (OCP) e InfoRow (SRP)
                CustomCard {
                    Text(
                        text = "Información Adicional",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    InfoRow(label = "Categoría:", value = exhibit.category.displayName)
                    InfoRow(label = "Fecha:", value = exhibit.historicalDate)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = exhibit.additionalInfo,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                        lineHeight = 24.sp
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}
