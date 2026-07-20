package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.theme.MuseumThemeMode
import com.example.virtualmuseum.ui.components.CategoryCard
import com.example.virtualmuseum.ui.components.FeaturedExhibitCard
import com.example.virtualmuseum.ui.components.MuseumCard
import com.example.virtualmuseum.ui.components.MuseumToolbar
import com.example.virtualmuseum.ui.components.SectionTitle
import com.example.virtualmuseum.ui.components.ThemeSelector

/**
 * SRP: Pantalla Home con responsabilidad única de componer la vista principal del museo.
 * State Hoisting: recibe todo el estado como parámetros y emite eventos hacia arriba.
 */
@Composable
fun HomeScreen(
    featuredExhibit: Exhibit?,
    exhibits: List<Exhibit>,
    favorites: Set<Int>,
    themeMode: MuseumThemeMode,
    onExhibitClick: (Int) -> Unit,
    onFavoriteToggle: (Exhibit) -> Unit,
    onCategoryClick: (ExhibitCategory) -> Unit,
    onNavigateToGallery: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToCategories: () -> Unit,
    onThemeSelected: (MuseumThemeMode) -> Unit,
    getCategoryCount: (ExhibitCategory) -> Int,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Virtual Museum",
                actions = {
                    IconButton(onClick = onNavigateToSearch) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Pieza Destacada
            if (featuredExhibit != null) {
                item {
                    SectionTitle(title = "Pieza Destacada")
                    FeaturedExhibitCard(
                        exhibit = featuredExhibit,
                        isFavorite = favorites.contains(featuredExhibit.id),
                        onClick = { onExhibitClick(featuredExhibit.id) },
                        onFavoriteToggle = { onFavoriteToggle(featuredExhibit) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            // Categorías
            item {
                SectionTitle(
                    title = "Coleccion",
                    actionText = "Ver todas",
                    onActionClick = onNavigateToCategories
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(ExhibitCategory.entries) { category ->
                        CategoryCard(
                            category = category,
                            exhibitCount = getCategoryCount(category),
                            onClick = { onCategoryClick(category) },
                            modifier = Modifier
                                .width(130.dp)
                                .height(130.dp)
                        )
                    }
                }
            }

            // Galería reciente
            item {
                SectionTitle(
                    title = "Galería",
                    actionText = "Ver toda",
                    onActionClick = onNavigateToGallery
                )
            }

            itemsIndexed(exhibits.take(5)) { _, exhibit ->
                MuseumCard(
                    exhibit = exhibit,
                    isFavorite = favorites.contains(exhibit.id),
                    onExhibitClick = { onExhibitClick(exhibit.id) },
                    onFavoriteToggle = { onFavoriteToggle(exhibit) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            // Selector de tema
            item {
                SectionTitle(title = "Personalización")
                ThemeSelector(
                    currentTheme = themeMode,
                    onThemeSelected = onThemeSelected
                )
            }
        }
    }
}
