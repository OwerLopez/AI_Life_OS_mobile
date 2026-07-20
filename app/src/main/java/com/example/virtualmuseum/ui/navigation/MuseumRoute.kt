package com.example.virtualmuseum.ui.navigation

/**
 * SRP: Clase sellada con responsabilidad única de definir las rutas de navegación.
 * Todas las rutas están desacopladas y centralizadas en un solo lugar.
 */
sealed class MuseumRoute(val route: String) {
    data object Home : MuseumRoute("home")
    data object Gallery : MuseumRoute("gallery")
    data object Categories : MuseumRoute("categories")
    data object Detail : MuseumRoute("detail/{exhibitId}") {
        fun createRoute(exhibitId: Int) = "detail/$exhibitId"
    }
    data object Favorites : MuseumRoute("favorites")
    data object Search : MuseumRoute("search")
    data object About : MuseumRoute("about")
}
