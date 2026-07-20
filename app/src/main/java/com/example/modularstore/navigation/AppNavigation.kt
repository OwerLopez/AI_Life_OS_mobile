package com.example.modularstore.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modularstore.ui.screens.*
import com.example.modularstore.ui.viewmodel.StoreViewModel
import com.example.modularstore.utils.Constants

/**
 * Navigation Compose controlador central.
 * Gestiona el mapeo de rutas ("home", "detail/{name}/{price}", "favorites", "cart", "categories")
 * permitiendo transiciones veloces acompañadas del ViewModel unificado.
 */
@Composable
fun AppNavigation(
    storeViewModel: StoreViewModel = viewModel()
) {
    val navController = rememberNavController()

    val productsList by storeViewModel.products.collectAsState()
    val cartMap by storeViewModel.cart.collectAsState()
    val themeMode by storeViewModel.themeMode.collectAsState()
    val backgroundMode by storeViewModel.backgroundMode.collectAsState()
    val typographyMode by storeViewModel.typographyMode.collectAsState()

    var selectedCategoryFilter by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Constants.ROUTE_HOME
    ) {
        composable(Constants.ROUTE_HOME) {
            HomeScreen(
                navController = navController,
                productsList = productsList,
                cartCount = cartMap.values.sum(),
                favoriteCount = productsList.filter { it.isFavorite }.size,
                currentTheme = themeMode,
                currentBackground = backgroundMode,
                currentTypography = typographyMode,
                onThemeChange = { selectedMode -> storeViewModel.setThemeMode(selectedMode) },
                onBackgroundChange = { selectedMode -> storeViewModel.setBackgroundMode(selectedMode) },
                onTypographyChange = { selectedMode -> storeViewModel.setTypographyMode(selectedMode) },
                onToggleFavorite = { product -> storeViewModel.toggleFavorite(product) },
                selectedCategory = selectedCategoryFilter,
                onCategoryChange = { selectedCategoryFilter = it }
            )
        }

        composable("detail/{name}/{price}") { backStack ->
            val name = backStack.arguments?.getString("name") ?: ""
            val price = backStack.arguments?.getString("price") ?: ""

            DetailScreen(
                name = name,
                price = price,
                productsList = productsList,
                onToggleFavorite = { storeViewModel.toggleFavorite(it) },
                onAddToCart = { storeViewModel.addToCart(it) },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Constants.ROUTE_FAVORITES) {
            FavoritesScreen(
                navController = navController,
                favoriteProducts = productsList.filter { it.isFavorite },
                onToggleFavorite = { storeViewModel.toggleFavorite(it) }
            )
        }

        composable(Constants.ROUTE_CART) {
            CartScreen(
                navController = navController,
                cartItems = cartMap,
                onIncrease = { storeViewModel.increaseCartQuantity(it) },
                onDecrease = { storeViewModel.decreaseCartQuantity(it) },
                onRemove = { storeViewModel.removeFromCart(it) },
                onCheckoutSuccess = { storeViewModel.clearCart() }
            )
        }

        composable(Constants.ROUTE_CATEGORIES) {
            CategoriesScreen(
                navController = navController,
                onCategorySelected = { selectedCategoryFilter = it }
            )
        }
    }
}
