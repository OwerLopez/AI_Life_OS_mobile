package com.example.virtualmuseum.domain.model

/**
 * Modelo principal que representa una pieza del museo virtual.
 * Implementa data class para garantizar inmutabilidad y facilitar el manejo de estado.
 */
data class Exhibit(
    val id: Int,
    val name: String,
    val category: ExhibitCategory,
    val description: String,
    val historicalDate: String,
    val additionalInfo: String,
    val imageResId: Int,
    val isFavorite: Boolean = false
)

/**
 * Categorías disponibles en el museo virtual.
 * Cada categoría tiene un nombre para mostrar, un ícono emoji y un color identificador.
 */
enum class ExhibitCategory(
    val displayName: String
) {
    ART("Arte"),
    TECHNOLOGY("Tecnología"),
    HISTORY("Historia"),
    SCIENCE("Ciencia")
}
