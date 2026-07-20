package com.example.modularstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.modularstore.data.FakeProducts
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.CategoryCard
import com.example.modularstore.utils.Constants

/**
 * Pantalla de Categorías.
 */
@Composable
fun CategoriesScreen(
    navController: NavController,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            AppToolbar(
                title = "Categorías de la Tienda",
                onBackClick = { navController.popBackStack() }
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            Text(
                text = "Explora por sección",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Text(
                text = "Encuentra periféricos, computadores de última gama y sistemas de audio envolventes seleccionados por expertos.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 160.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(FakeProducts.categories) { category ->
                    CategoryCard(
                        category = category,
                        onCategoryClick = { selected ->
                            onCategorySelected(selected)
                            navController.navigate(Constants.ROUTE_HOME) {
                                popUpTo(Constants.ROUTE_HOME) { inclusive = true }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
