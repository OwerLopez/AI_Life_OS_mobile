package com.example.virtualmuseum.domain.contracts

import com.example.virtualmuseum.domain.model.Exhibit

/**
 * ISP - Interface Segregation Principle.
 * Interfaz específica para operaciones de búsqueda.
 * Solo las pantallas que implementan búsqueda dependen de esta interfaz.
 */
interface Searchable {
    fun search(query: String): List<Exhibit>
}
