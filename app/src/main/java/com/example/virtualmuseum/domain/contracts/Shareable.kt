package com.example.virtualmuseum.domain.contracts

import com.example.virtualmuseum.domain.model.Exhibit

/**
 * ISP - Interface Segregation Principle.
 * Interfaz específica para operaciones de compartir contenido.
 * Solo las pantallas que necesitan compartir dependen de esta interfaz.
 */
interface Shareable {
    fun getShareText(exhibit: Exhibit): String
}
