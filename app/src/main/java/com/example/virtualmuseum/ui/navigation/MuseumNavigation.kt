package com.example.virtualmuseum.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.ui.screens.AboutScreen
import com.example.virtualmuseum.ui.screens.CategoriesScreen
import com.example.virtualmuseum.ui.screens.DetailScreen
import com.example.virtualmuseum.ui.screens.FavoritesScreen
import com.example.virtualmuseum.ui.screens.GalleryScreen
import com.example.virtualmuseum.ui.screens.HomeScreen
import com.example.virtualmuseum.ui.screens.SearchScreen
import com.example.virtualmuseum.viewmodel.MuseumViewModel

/**
 * Elementos de la barra de navegación inferior.
 */
data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

private val bottomNavItems = listOf(
    BottomNavItem(MuseumRoute.Home.route, Icons.Default.Home, "Inicio"),
    BottomNavItem(MuseumRoute.Gallery.route, Icons.Default.Museum, "Galería"),
    BottomNavItem(MuseumRoute.Categories.route, Icons.Default.Map, "Salas"),
    BottomNavItem(MuseumRoute.Favorites.route, Icons.Default.Favorite, "Favoritos"),
    BottomNavItem(MuseumRoute.About.route, Icons.Default.Info, "Info")
)

/**
 * SRP: Composable de navegación con responsabilidad única de gestionar las rutas.
 * Desacopla la navegación del contenido de las pantallas.
 */
@Composable
fun MuseumNavigation(
    viewModel: MuseumViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Rutas donde se muestra la barra de navegación inferior
    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MuseumRoute.Home.route,
            modifier = modifier.padding(innerPadding)
        ) {
            composable(MuseumRoute.Home.route) {
                HomeScreen(
                    featuredExhibit = uiState.featuredExhibit,
                    exhibits = uiState.allExhibits,
                    favorites = uiState.favorites,
                    themeMode = uiState.themeMode,
                    onExhibitClick = { id ->
                        navController.navigate(MuseumRoute.Detail.createRoute(id))
                    },
                    onFavoriteToggle = { exhibit -> viewModel.toggleFavorite(exhibit) },
                    onCategoryClick = { category ->
                        navController.navigate(MuseumRoute.Gallery.route)
                    },
                    onNavigateToGallery = {
                        navController.navigate(MuseumRoute.Gallery.route)
                    },
                    onNavigateToSearch = {
                        navController.navigate(MuseumRoute.Search.route)
                    },
                    onNavigateToCategories = {
                        navController.navigate(MuseumRoute.Categories.route)
                    },
                    onThemeSelected = { mode -> viewModel.setThemeMode(mode) },
                    getCategoryCount = { category ->
                        viewModel.getExhibitsByCategory(category).size
                    }
                )
            }

            composable(MuseumRoute.Gallery.route) {
                GalleryScreen(
                    exhibits = uiState.allExhibits,
                    favorites = uiState.favorites,
                    onExhibitClick = { id ->
                        navController.navigate(MuseumRoute.Detail.createRoute(id))
                    },
                    onFavoriteToggle = { exhibit -> viewModel.toggleFavorite(exhibit) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(MuseumRoute.Categories.route) {
                CategoriesScreen(
                    onCategoryClick = { category ->
                        navController.navigate(MuseumRoute.Gallery.route)
                    },
                    onBackClick = { navController.popBackStack() },
                    getCategoryCount = { category ->
                        viewModel.getExhibitsByCategory(category).size
                    }
                )
            }

            composable(
                route = MuseumRoute.Detail.route,
                arguments = listOf(navArgument("exhibitId") { type = NavType.IntType })
            ) { backStackEntry ->
                val exhibitId = backStackEntry.arguments?.getInt("exhibitId") ?: 0
                val exhibit = viewModel.getExhibitById(exhibitId)

                DetailScreen(
                    exhibit = exhibit,
                    isFavorite = uiState.favorites.contains(exhibitId),
                    onFavoriteToggle = {
                        exhibit?.let { viewModel.toggleFavorite(it) }
                    },
                    onShareClick = {
                        // Shareable (ISP) - genera texto para compartir
                        exhibit?.let { viewModel.getShareText(it) }
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(MuseumRoute.Favorites.route) {
                FavoritesScreen(
                    favoriteExhibits = viewModel.getFavorites(),
                    favorites = uiState.favorites,
                    onExhibitClick = { id ->
                        navController.navigate(MuseumRoute.Detail.createRoute(id))
                    },
                    onFavoriteToggle = { exhibit -> viewModel.toggleFavorite(exhibit) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(MuseumRoute.Search.route) {
                SearchScreen(
                    allExhibits = uiState.allExhibits,
                    favorites = uiState.favorites,
                    onSearch = { query -> viewModel.search(query) },
                    onExhibitClick = { id ->
                        navController.navigate(MuseumRoute.Detail.createRoute(id))
                    },
                    onFavoriteToggle = { exhibit -> viewModel.toggleFavorite(exhibit) },
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(MuseumRoute.About.route) {
                AboutScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
