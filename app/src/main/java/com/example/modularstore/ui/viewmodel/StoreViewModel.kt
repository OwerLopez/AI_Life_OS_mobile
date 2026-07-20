package com.example.modularstore.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.modularstore.data.FakeProducts
import com.example.modularstore.model.Product
import com.example.modularstore.ui.theme.AppBackgroundMode
import com.example.modularstore.ui.theme.AppThemeMode
import com.example.modularstore.ui.theme.AppTypographyMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel central de la aplicación Modular Store.
 * Implementa el State Hoisting y descentraliza la lógica de negocio de los componentes visuales.
 */
class StoreViewModel : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(FakeProducts.items)
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _cart = MutableStateFlow<Map<Product, Int>>(emptyMap())
    val cart: StateFlow<Map<Product, Int>> = _cart.asStateFlow()

    private val _themeMode = MutableStateFlow(AppThemeMode.BLUE)
    val themeMode: StateFlow<AppThemeMode> = _themeMode.asStateFlow()

    private val _backgroundMode = MutableStateFlow(AppBackgroundMode.LIGHT)
    val backgroundMode: StateFlow<AppBackgroundMode> = _backgroundMode.asStateFlow()

    private val _typographyMode = MutableStateFlow(AppTypographyMode.MODERN)
    val typographyMode: StateFlow<AppTypographyMode> = _typographyMode.asStateFlow()

    fun setThemeMode(mode: AppThemeMode) {
        _themeMode.value = mode
        if (mode == AppThemeMode.PREMIUM) {
            _backgroundMode.value = AppBackgroundMode.PREMIUM
            _typographyMode.value = AppTypographyMode.CLASSIC
        }
    }

    fun setBackgroundMode(mode: AppBackgroundMode) {
        _backgroundMode.value = mode
    }

    fun setTypographyMode(mode: AppTypographyMode) {
        _typographyMode.value = mode
    }

    fun toggleFavorite(product: Product) {
        _products.update { currentList ->
            currentList.map { item ->
                if (item.id == product.id) {
                    item.copy(isFavorite = !item.isFavorite)
                } else {
                    item
                }
            }
        }
        
        _cart.update { currentCart ->
            currentCart.mapKeys { entry ->
                if (entry.key.id == product.id) {
                    entry.key.copy(isFavorite = !entry.key.isFavorite)
                } else {
                    entry.key
                }
            }
        }
    }

    fun getProductById(id: Int): Product? {
        return _products.value.find { it.id == id }
    }

    fun addToCart(product: Product) {
        _cart.update { currentCart ->
            val updatedMap = currentCart.toMutableMap()
            val existingProductKey = updatedMap.keys.find { it.id == product.id }
            
            if (existingProductKey != null) {
                updatedMap[existingProductKey] = (updatedMap[existingProductKey] ?: 0) + 1
            } else {
                updatedMap[product] = 1
            }
            updatedMap
        }
    }

    fun increaseCartQuantity(product: Product) {
        _cart.update { currentCart ->
            val updatedMap = currentCart.toMutableMap()
            val key = updatedMap.keys.find { it.id == product.id }
            if (key != null) {
                updatedMap[key] = (updatedMap[key] ?: 0) + 1
            }
            updatedMap
        }
    }

    fun decreaseCartQuantity(product: Product) {
        _cart.update { currentCart ->
            val updatedMap = currentCart.toMutableMap()
            val key = updatedMap.keys.find { it.id == product.id }
            if (key != null) {
                val currentQty = updatedMap[key] ?: 0
                if (currentQty <= 1) {
                    updatedMap.remove(key)
                } else {
                    updatedMap[key] = currentQty - 1
                }
            }
            updatedMap
        }
    }

    fun removeFromCart(product: Product) {
        _cart.update { currentCart ->
            val updatedMap = currentCart.toMutableMap()
            val key = updatedMap.keys.find { it.id == product.id }
            if (key != null) {
                updatedMap.remove(key)
            }
            updatedMap
        }
    }

    fun clearCart() {
        _cart.value = emptyMap()
    }
}
