package com.example.modularstore.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.modularstore.data.CategoryInfo
import com.example.modularstore.data.FakeProducts
import com.example.modularstore.model.Product
import com.example.modularstore.ui.components.*
import com.example.modularstore.ui.theme.AppBackgroundMode
import com.example.modularstore.ui.theme.AppThemeMode
import com.example.modularstore.ui.theme.AppTypographyMode
import com.example.modularstore.utils.Constants

/**
 * HomeScreen Principal.
 * Reúne de forma modular todos los componentes reusables requeridos para el laboratorio.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    navController: NavController,
    productsList: List<Product>,
    cartCount: Int,
    favoriteCount: Int,
    currentTheme: AppThemeMode,
    currentBackground: AppBackgroundMode,
    currentTypography: AppTypographyMode,
    onThemeChange: (AppThemeMode) -> Unit,
    onBackgroundChange: (AppBackgroundMode) -> Unit,
    onTypographyChange: (AppTypographyMode) -> Unit,
    onToggleFavorite: (Product) -> Unit,
    selectedCategory: String,
    onCategoryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredProducts = remember(productsList, searchQuery, selectedCategory) {
        productsList.filter { product ->
            val matchesCategory = if (selectedCategory.isEmpty()) {
                true
            } else {
                product.category.trim().lowercase() == selectedCategory.trim().lowercase()
            }
            val matchesQuery = product.name.contains(searchQuery, ignoreCase = true) ||
                    product.description.contains(searchQuery, ignoreCase = true) ||
                    product.category.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }

    Scaffold(
        topBar = {
            AppToolbar(
                title = "Modular Store",
                actions = {
                    IconButton(onClick = { navController.navigate(Constants.ROUTE_CATEGORIES) }) {
                        Icon(
                            imageVector = Icons.Outlined.Category,
                            contentDescription = "Ver Categorías",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    IconButton(onClick = { navController.navigate(Constants.ROUTE_FAVORITES) }) {
                        BadgedBox(
                            badge = {
                                if (favoriteCount > 0) {
                                    Badge(
                                        containerColor = Color.Red,
                                        contentColor = Color.White
                                    ) {
                                        Text(text = favoriteCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.FavoriteBorder,
                                contentDescription = "Ver Favoritos",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    IconButton(onClick = { navController.navigate(Constants.ROUTE_CART) }) {
                        BadgedBox(
                            badge = {
                                if (cartCount > 0) {
                                    Badge(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ) {
                                        Text(text = cartCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Ver Carrito",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 14.dp)
        ) {
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )

            ThemeSelector(
                currentTheme = currentTheme,
                currentBackground = currentBackground,
                currentTypography = currentTypography,
                onThemeSelected = onThemeChange,
                onBackgroundSelected = onBackgroundChange,
                onTypographySelected = onTypographyChange,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Text(
                text = "Categorías Populares",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item {
                    val isAllSelected = selectedCategory.isEmpty()
                    InputChip(
                        selected = isAllSelected,
                        onClick = { onCategoryChange("") },
                        label = { Text("Ver Todo") },
                        leadingIcon = if (isAllSelected) {
                            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null,
                        colors = InputChipDefaults.inputChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }

                items(FakeProducts.categories) { category ->
                    val isSelected = selectedCategory.trim().lowercase() == category.name.trim().lowercase()
                    InputChip(
                        selected = isSelected,
                        onClick = { onCategoryChange(category.name) },
                        label = { Text(category.name) },
                        leadingIcon = if (isSelected) {
                            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null,
                        colors = InputChipDefaults.inputChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedCategory.isNotEmpty()) "Sección: $selectedCategory" else "Catálogo Completo",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (filteredProducts.isNotEmpty()) {
                    Text(
                        text = "${filteredProducts.size} resultados",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (filteredProducts.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Sin resultados",
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No se encontraron coincidencias",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Intente ajustar la palabra de búsqueda o seleccione otra categoría.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(filteredProducts) { product ->
                        ProductCard(
                            product = product,
                            onViewDetail = { selected ->
                                navController.navigate("detail/${selected.name}/${selected.price}")
                            },
                            onToggleFavorite = onToggleFavorite,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
