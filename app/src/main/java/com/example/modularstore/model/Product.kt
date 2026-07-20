package com.example.modularstore.model

/**
 * Representa un producto en la tienda modular.
 * Cumple con los requerimientos del Laboratorio 5.
 */
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val longDescription: String = "",
    val price: Double,
    val category: String = "General",
    val imageUrl: String = "",
    val rating: Double = 4.5,
    val isFavorite: Boolean = false
)
