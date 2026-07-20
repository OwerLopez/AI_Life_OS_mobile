package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.ui.components.EmptyState
import com.example.virtualmuseum.ui.components.MuseumCard
import com.example.virtualmuseum.ui.components.MuseumToolbar
import com.example.virtualmuseum.ui.components.SearchBar

/**
 * SRP: Pantalla de búsqueda con responsabilidad única de buscar piezas.
 * ISP: Solo depende de la funcionalidad de búsqueda (Searchable).
 * Usa remember y mutableStateOf para búsqueda reactiva local,
 * delegando la lógica de filtrado al ViewModel.
 */
@Composable
fun SearchScreen(
    allExhibits: List<Exhibit>,
    favorites: Set<Int>,
    onSearch: (String) -> List<Exhibit>,
    onExhibitClick: (Int) -> Unit,
    onFavoriteToggle: (Exhibit) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var searchResults by remember { mutableStateOf(allExhibits) }

    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Buscar",
                showBackButton = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SearchBar(
                query = searchQuery,
                onQueryChange = { query ->
                    searchQuery = query
                    searchResults = onSearch(query)
                }
            )

            if (searchResults.isEmpty() && searchQuery.isNotEmpty()) {
                EmptyState(
                    icon = Icons.Default.Search,
                    title = "Sin resultados",
                    subtitle = "No se encontraron piezas para\n\"$searchQuery\""
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(searchResults, key = { it.id }) { exhibit ->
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
}
