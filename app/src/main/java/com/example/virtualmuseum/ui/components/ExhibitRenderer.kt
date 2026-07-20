package com.example.virtualmuseum.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.Exhibit

/**
 * LSP: Interfaz base para los renderizadores de piezas.
 * Permite intercambiar la vista compacta y detallada sin romper el comportamiento de la lista.
 */
interface ExhibitRenderer {
    @Composable
    fun Render(
        exhibit: Exhibit,
        isFavorite: Boolean,
        onClick: () -> Unit,
        onFavoriteToggle: () -> Unit,
        modifier: Modifier
    )
}

/**
 * Implementación 1: Vista compacta (lista estándar)
 */
class CompactExhibitRenderer : ExhibitRenderer {
    @Composable
    override fun Render(
        exhibit: Exhibit,
        isFavorite: Boolean,
        onClick: () -> Unit,
        onFavoriteToggle: () -> Unit,
        modifier: Modifier
    ) {
        MuseumCard(
            exhibit = exhibit,
            isFavorite = isFavorite,
            onExhibitClick = onClick,
            onFavoriteToggle = onFavoriteToggle,
            modifier = modifier
        )
    }
}

/**
 * Implementación 2: Vista detallada (tarjetas grandes tipo Instagram/Pinterest)
 */
class DetailedExhibitRenderer : ExhibitRenderer {
    @Composable
    override fun Render(
        exhibit: Exhibit,
        isFavorite: Boolean,
        onClick: () -> Unit,
        onFavoriteToggle: () -> Unit,
        modifier: Modifier
    ) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column {
                // Imagen grande
                Image(
                    painter = painterResource(id = exhibit.imageResId),
                    contentDescription = exhibit.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                // Contenido inferior
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = exhibit.category.iconVector,
                                    contentDescription = null,
                                    tint = getCategoryColor(exhibit.category),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = exhibit.category.displayName,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = getCategoryColor(exhibit.category)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = exhibit.name,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(50)
                                )
                        ) {
                            FavoriteButton(
                                isFavorite = isFavorite,
                                onToggle = onFavoriteToggle
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = exhibit.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
