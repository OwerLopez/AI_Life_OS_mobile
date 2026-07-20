package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ViewList
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.ui.components.CompactExhibitRenderer
import com.example.virtualmuseum.ui.components.DetailedExhibitRenderer
import com.example.virtualmuseum.ui.components.EmptyState
import com.example.virtualmuseum.ui.components.ExhibitRenderer
import com.example.virtualmuseum.ui.components.MuseumToolbar

/**
 * SRP: Pantalla de galería con responsabilidad única de listar piezas del museo.
 * LSP: Usa ExhibitRenderer intercambiable (Compact/Detailed) sin romper comportamiento.
 */
@Composable
fun GalleryScreen(
    exhibits: List<Exhibit>,
    favorites: Set<Int>,
    onExhibitClick: (Int) -> Unit,
    onFavoriteToggle: (Exhibit) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // LSP: El renderizador puede intercambiarse dinámicamente
    var isDetailedView by remember { mutableStateOf(true) }
    val renderer: ExhibitRenderer = if (isDetailedView) {
        remember { DetailedExhibitRenderer() }
    } else {
        remember { CompactExhibitRenderer() }
    }

    var selectedCategory by remember { mutableStateOf<ExhibitCategory?>(null) }

    val filteredExhibits = if (selectedCategory != null) {
        exhibits.filter { it.category == selectedCategory }
    } else {
        exhibits
    }

    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Galería",
                showBackButton = true,
                onBackClick = onBackClick,
                actions = {
                    IconButton(onClick = { isDetailedView = !isDetailedView }) {
                        Icon(
                            imageVector = if (isDetailedView) Icons.Default.ViewList else Icons.Default.GridView,
                            contentDescription = if (isDetailedView) "Vista compacta" else "Vista detallada"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Filtros por categoría
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("Todas") }
                )
                ExhibitCategory.entries.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = if (selectedCategory == category) null else category
                        },
                        label = { Text(category.displayName) }
                    )
                }
            }

            if (filteredExhibits.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.Search,
                    title = "Sin resultados",
                    subtitle = "No hay piezas en esta categoría"
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredExhibits, key = { it.id }) { exhibit ->
                        // LSP: Ambos renderizadores se usan de forma intercambiable
                        renderer.Render(
                            exhibit = exhibit,
                            isFavorite = favorites.contains(exhibit.id),
                            onClick = { onExhibitClick(exhibit.id) },
                            onFavoriteToggle = { onFavoriteToggle(exhibit) },
                            modifier = Modifier
                        )
                    }
                }
            }
        }
    }
}
