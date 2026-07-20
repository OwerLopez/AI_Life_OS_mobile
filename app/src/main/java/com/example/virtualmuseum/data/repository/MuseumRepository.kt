package com.example.virtualmuseum.data.repository

import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory

/**
 * DIP - Dependency Inversion Principle.
 * Abstracción del repositorio de datos del museo.
 * Los ViewModels dependen de esta interfaz, nunca de la implementación concreta.
 * Extiende las interfaces segregadas (ISP) necesarias para el acceso a datos.
 */
interface MuseumRepository {
    fun getAllExhibits(): List<Exhibit>
    fun getExhibitById(id: Int): Exhibit?
    fun getExhibitsByCategory(category: ExhibitCategory): List<Exhibit>
    fun getFeaturedExhibit(): Exhibit
    fun searchExhibits(query: String): List<Exhibit>
}
