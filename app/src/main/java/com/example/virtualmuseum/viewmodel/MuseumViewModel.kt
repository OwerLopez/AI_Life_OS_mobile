package com.example.virtualmuseum.viewmodel

import androidx.lifecycle.ViewModel
import com.example.virtualmuseum.data.repository.MuseumRepository
import com.example.virtualmuseum.data.repository.MuseumRepositoryImpl
import com.example.virtualmuseum.domain.contracts.Favoriteable
import com.example.virtualmuseum.domain.contracts.Searchable
import com.example.virtualmuseum.domain.contracts.Shareable
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.theme.MuseumThemeMode
import com.example.virtualmuseum.ui.state.MuseumUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel principal de la aplicación Virtual Museum.
 *
 * DIP: Depende de la abstracción MuseumRepository, no de la implementación concreta.
 * ISP: Implementa Favoriteable, Searchable y Shareable por separado.
 * SRP: Gestiona exclusivamente el estado de la UI y la lógica de negocio del museo.
 * State Hoisting: La UI observa el estado, el ViewModel lo gestiona.
 */
class MuseumViewModel(
    private val repository: MuseumRepository = MuseumRepositoryImpl()
) : ViewModel(), Favoriteable, Searchable, Shareable {

    private val _uiState = MutableStateFlow(MuseumUiState())
    val uiState: StateFlow<MuseumUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        val allExhibits = repository.getAllExhibits()
        val featured = repository.getFeaturedExhibit()
        _uiState.update { state ->
            state.copy(
                allExhibits = allExhibits,
                filteredExhibits = allExhibits,
                featuredExhibit = featured
            )
        }
    }

    // ===================== Favoriteable (ISP) =====================

    override fun toggleFavorite(exhibit: Exhibit) {
        _uiState.update { state ->
            val updatedFavorites = state.favorites.toMutableSet()
            if (updatedFavorites.contains(exhibit.id)) {
                updatedFavorites.remove(exhibit.id)
            } else {
                updatedFavorites.add(exhibit.id)
            }
            state.copy(favorites = updatedFavorites)
        }
    }

    override fun isFavorite(exhibitId: Int): Boolean {
        return _uiState.value.favorites.contains(exhibitId)
    }

    override fun getFavorites(): List<Exhibit> {
        val state = _uiState.value
        return state.allExhibits.filter { state.favorites.contains(it.id) }
    }

    // ===================== Searchable (ISP) =====================

    override fun search(query: String): List<Exhibit> {
        return repository.searchExhibits(query)
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            val filtered = if (query.isBlank()) {
                state.allExhibits
            } else {
                repository.searchExhibits(query)
            }
            state.copy(
                searchQuery = query,
                filteredExhibits = filtered
            )
        }
    }

    // ===================== Shareable (ISP) =====================

    override fun getShareText(exhibit: Exhibit): String {
        return "🏛️ ${exhibit.name}\n" +
                "📂 ${exhibit.category.displayName}\n" +
                "📅 ${exhibit.historicalDate}\n\n" +
                exhibit.description +
                "\n\n— Virtual Museum App"
    }

    // ===================== Navegación por categorías =====================

    fun getExhibitsByCategory(category: ExhibitCategory): List<Exhibit> {
        return repository.getExhibitsByCategory(category)
    }

    fun getExhibitById(id: Int): Exhibit? {
        return repository.getExhibitById(id)
    }

    // ===================== Tema =====================

    fun setThemeMode(mode: MuseumThemeMode) {
        _uiState.update { it.copy(themeMode = mode) }
    }
}
