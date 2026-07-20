package com.example.virtualmuseum.ui.state

import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.theme.MuseumThemeMode

/**
 * Estado centralizado de la aplicación del museo.
 * Facilita el State Hoisting: la UI solo observa este estado,
 * y el ViewModel es el único que lo modifica.
 */
data class MuseumUiState(
    val allExhibits: List<Exhibit> = emptyList(),
    val filteredExhibits: List<Exhibit> = emptyList(),
    val featuredExhibit: Exhibit? = null,
    val favorites: Set<Int> = emptySet(),
    val searchQuery: String = "",
    val selectedCategory: ExhibitCategory? = null,
    val themeMode: MuseumThemeMode = MuseumThemeMode.CLASSIC
)
