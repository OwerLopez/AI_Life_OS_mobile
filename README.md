# Modular Store App - Jetpack Compose

Este proyecto es una aplicación de comercio electrónico (e-commerce) desarrollada de manera nativa para Android utilizando **Jetpack Compose** y los principios arquitectónicos de **Clean UI** y **State Hoisting**. 

## 🚀 Funcionalidades Principales

*   **Arquitectura Modular:** Componentes visuales atómicos e independientes (`ProductCard`, `CategoryCard`, `AppButton`).
*   **State Hoisting (UDF):** Flujo de Datos Unidireccional. Todo el estado está centralizado en un `ViewModel` reactivo usando `StateFlow` y eventos.
*   **Gestor de Temas Dinámicos:** Selector personalizado que permite al usuario combinar independientemente el **Color Principal**, el **Fondo** y la **Tipografía** (incluyendo el exclusivo modo "Premium").
*   **Navegación Fluida:** Enrutamiento nativo con `Navigation Compose` pasando identificadores únicos entre `HomeScreen`, `DetailScreen`, `CartScreen` y `FavoritesScreen`.
*   **Carrito de Compras Reactivo:** Sistema inteligente basado en `Map<Product, Int>` para gestionar cantidades exactas de productos y subtotal sin duplicidad.
*   **Buscador Inteligente:** `SearchBar` reactiva que filtra productos en tiempo real, operando de manera cruzada con categorías seleccionadas (`Chips`).

## 🛠️ Tecnologías y Librerías

*   **Lenguaje:** Kotlin
*   **UI Framework:** Jetpack Compose (Material Design 3)
*   **Arquitectura:** MVVM (Model-View-ViewModel) con StateFlow y Corrutinas.
*   **Navegación:** `androidx.navigation:navigation-compose`

## 📂 Estructura del Proyecto

*   `data/`: Información inicial y repositorios simulados.
*   `model/`: Entidades de dominio libres de estado (Data Classes).
*   `navigation/`: Rutas y orquestación principal del `NavHost`.
*   `ui/components/`: Piezas de Lego reutilizables, sin estado.
*   `ui/screens/`: Pantallas completas que ensamblan los componentes e inyectan el estado del ViewModel.
*   `ui/theme/`: Configuración del Design System (M3) y el selector de modo dinámico.
*   `ui/viewmodel/`: `StoreViewModel` (La única fuente de verdad SSOT).

## 🧑‍💻 Autor

*   **Ower Frank Lopez Arela**
*   Desarrollado para la asignatura "Desarrollo Avanzado en Nuevas Plataformas" - UNSA 2026.

## 📄 Licencia

Este proyecto es un trabajo académico y se comparte exclusivamente con fines educativos y de demostración técnica de capacidades en Arquitectura Jetpack Compose.
