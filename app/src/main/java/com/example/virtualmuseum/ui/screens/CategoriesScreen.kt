package com.example.virtualmuseum.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.ui.components.CategoryCard
import com.example.virtualmuseum.ui.components.MuseumToolbar

/**
 * SRP: Pantalla de categorías con responsabilidad única de mostrar las colecciones.
 * State Hoisting: recibe estado y emite eventos.
 */
@Composable
fun CategoriesScreen(
    onCategoryClick: (ExhibitCategory) -> Unit,
    onBackClick: () -> Unit,
    getCategoryCount: (ExhibitCategory) -> Int,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            MuseumToolbar(
                title = "Colecciones",
                showBackButton = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ExhibitCategory.entries) { category ->
                CategoryCard(
                    category = category,
                    exhibitCount = getCategoryCount(category),
                    onClick = { onCategoryClick(category) },
                    modifier = Modifier.height(140.dp)
                )
            }
        }
    }
}
