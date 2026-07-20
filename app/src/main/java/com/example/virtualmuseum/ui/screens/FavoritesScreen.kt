package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.ui.components.EmptyState
import com.example.virtualmuseum.ui.components.MuseumCard
import com.example.virtualmuseum.ui.components.MuseumToolbar

/**
 * SRP: Pantalla de favoritos con responsabilidad única de listar piezas marcadas como favoritas.
 * ISP: Solo depende de la funcionalidad de favoritos (Favoriteable), no de búsqueda ni compartir.
 */
@Composable
fun FavoritesScreen(
    favoriteExhibits: List<Exhibit>,
    favorites: Set<Int>,
    onExhibitClick: (Int) -> Unit,
    onFavoriteToggle: (Exhibit) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Favoritos",
                showBackButton = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        if (favoriteExhibits.isEmpty()) {
            EmptyState(
                icon = Icons.Default.Favorite,
                title = "Sin favoritos",
                subtitle = "Agrega piezas a tus favoritos\npresionando el corazón",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        } else {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favoriteExhibits, key = { it.id }) { exhibit ->
                    MuseumCard(
                        exhibit = exhibit,
                        isFavorite = favorites.contains(exhibit.id),
                        onExhibitClick = { onExhibitClick(exhibit.id) },
                        onFavoriteToggle = { onFavoriteToggle(exhibit) }
                    )
                }
            }
        }
    }
}
