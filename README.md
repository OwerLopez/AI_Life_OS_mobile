# Virtual Museum App 🏛️

**Desarrollo Avanzado en Nuevas Plataformas - UNSA**  
**Laboratorio 6:** SOLID en Compose - Refactorización de UI  
**Autor:** Ower Frank Lopez Arela  
**Docente:** MSc. Norman Patrick Harvey Arce  

---

## 📖 Descripción del Proyecto
Virtual Museum App es un museo digital interactivo desarrollado nativamente para Android utilizando **Jetpack Compose**. La aplicación permite a los usuarios explorar una rica colección de 15 piezas históricas, categorizadas en pintura, escultura, ciencia y reliquias. 

El objetivo principal de este laboratorio es **demostrar la aplicación rigurosa de los principios SOLID** y **Clean Architecture** en un entorno declarativo, abandonando el código monolítico ("Spaghetti Code") para lograr componentes UI testeables, reusables y altamente escalables.

## 🚀 Características Principales
* **Exploración Interactiva (Home & Gallery):** Listas perezosas (`LazyRow` y `LazyColumn`) fluidas para navegar por obras maestras mundiales.
* **Sistema de Búsqueda:** Búsqueda reactiva e inmediata a través del ViewModel.
* **Favoritos (State Hoisting):** Sistema de estado inmutable para marcar piezas favoritas persistentes en memoria durante el ciclo de vida de la app.
* **Diseño Inmersivo (Material 3):** Implementación avanzada de **Material Design 3**, con soporte total para **Modo Oscuro**, tipografía estilizada y vistas Edge-to-Edge.
* **Navigation Compose:** Grafo de navegación centralizado y libre de Fragments/Intents para saltar dinámicamente entre el Home, Galería, Detalles y Favoritos.

---

## 🏛️ Arquitectura Implementada (Clean Architecture + MVVM)
La aplicación está rígidamente separada en capas funcionales para evitar acoplamiento:

1. **Capa UI (Presentación):** Dividida en `components` (botones, tarjetas puras) y `screens` (lienzos reactivos sin estado interno).
2. **Capa ViewModel:** `MuseumViewModel` actúa como orquestador, manteniendo y mutando el `MuseumUiState` mediante `StateFlow`.
3. **Capa Domain:** Modelos de datos (`Exhibit`, `ExhibitCategory`) e interfaces específicas (Contratos).
4. **Capa Data:** `MuseumRepositoryImpl` proporciona los datos locales sin que el ViewModel sepa de su implementación real.

---

## 🧩 Aplicación de Principios SOLID en Compose

* **S - Single Responsibility Principle (SRP):** 
  Descomposición visual. Ej: `MuseumCard` sólo pinta la tarjeta, no gestiona bases de datos ni navegaciones. 
* **O - Open/Closed Principle (OCP):** 
  Uso intensivo de **Slots** en Compose. Ej: `CustomCard` expone una lambda `content: @Composable () -> Unit`, permitiendo inyectar cualquier diseño en su interior sin modificar su clase original.
* **L - Liskov Substitution Principle (LSP):** 
  Uso de la interfaz `ExhibitRenderer` en la Galería, que puede alternarse entre `CompactExhibitRenderer` o `DetailedExhibitRenderer` dinámicamente sin romper la UI.
* **I - Interface Segregation Principle (ISP):** 
  Interfaces granulares en la capa de dominio (`Favoriteable`, `Searchable`, `Shareable`) para que las pantallas inyecten solo las acciones que realmente necesitan.
* **D - Dependency Inversion Principle (DIP):** 
  El ViewModel inyecta la abstracción `MuseumRepository` y no la implementación concreta `MuseumRepositoryImpl`, preparándolo para el futuro (ej. migrar a Retrofit/Room).

---

## 🛠️ Stack Tecnológico
* **Lenguaje:** Kotlin
* **UI Framework:** Jetpack Compose
* **Design System:** Material Design 3 (Material You)
* **Navegación:** Navigation Compose
* **Arquitectura:** MVVM, Clean Architecture, Feature-Driven
* **IDE:** Android Studio

## 📥 Instalación
1. Clona este repositorio o descarga la carpeta `APLICACION`.
2. Ábrelo en **Android Studio (Ladybug / Koala o superior)**.
3. Espera a que **Gradle** sincronice las dependencias de Compose y Navigation.
4. Ejecútalo en un emulador Android (API 24+) o un dispositivo físico.

---
*Desarrollado para la Facultad de Ingeniería de Producción y Servicios (EPIS) - Universidad Nacional de San Agustín de Arequipa (UNSA), 2026.*
