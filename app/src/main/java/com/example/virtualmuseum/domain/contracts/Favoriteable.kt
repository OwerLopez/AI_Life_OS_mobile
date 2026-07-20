package com.example.virtualmuseum.domain.contracts

import com.example.virtualmuseum.domain.model.Exhibit

/**
 * ISP - Interface Segregation Principle.
 * Interfaz específica para operaciones de favoritos.
 * Solo las pantallas que manejan favoritos dependen de esta interfaz.
 */
interface Favoriteable {
    fun toggleFavorite(exhibit: Exhibit)
    fun isFavorite(exhibitId: Int): Boolean
    fun getFavorites(): List<Exhibit>
}
