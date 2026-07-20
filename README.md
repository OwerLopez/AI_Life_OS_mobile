# AI Life OS

### Tu segundo cerebro inteligente personal

AI Life OS es una aplicación Android nativa que centraliza notas y tareas personales y utiliza inteligencia artificial real (Google Gemini) para resumirlas, clasificarlas y etiquetarlas automáticamente. Está construida como un producto comercial completo — sin datos simulados, sin pantallas de relleno y sin atajos de laboratorio — sobre una arquitectura modular de nivel profesional.

Proyecto final del curso **Desarrollo Avanzado en Nuevas Plataformas**, Universidad Nacional de San Agustín de Arequipa.

---

## Tabla de contenidos

- [Visión general](#visión-general)
- [Capturas de pantalla](#capturas-de-pantalla)
- [Funcionalidades](#funcionalidades)
- [Arquitectura](#arquitectura)
- [Stack tecnológico](#stack-tecnológico)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Puesta en marcha](#puesta-en-marcha)
- [Seguridad](#seguridad)
- [Pruebas](#pruebas)
- [Estado del proyecto](#estado-del-proyecto)
- [Autor](#autor)

---

## Visión general

La información personal —ideas, apuntes de reuniones, pendientes— suele dispersarse entre demasiadas aplicaciones y pierde valor cuando nadie la organiza. AI Life OS resuelve ese problema centralizando la captura de notas y tareas en un solo lugar y delegando en un modelo de lenguaje las tareas repetitivas de clasificación y resumen, para que el usuario se concentre únicamente en capturar sus ideas.

El proyecto no es una demostración académica: implementa autenticación real, persistencia local verdadera, sincronización en la nube, procesamiento con IA real y trabajo en segundo plano, todo verificado de inicio a fin en dispositivos reales.

## Capturas de pantalla

<table>
  <tr>
    <td><img src="docs/screenshots/welcome.png" width="220" alt="Pantalla de bienvenida"/></td>
    <td><img src="docs/screenshots/login.png" width="220" alt="Inicio de sesión"/></td>
    <td><img src="docs/screenshots/home.png" width="220" alt="Panel de inicio"/></td>
    <td><img src="docs/screenshots/notes.png" width="220" alt="Lista de notas"/></td>
  </tr>
  <tr>
    <td align="center"><sub>Bienvenida</sub></td>
    <td align="center"><sub>Inicio de sesión</sub></td>
    <td align="center"><sub>Panel de inicio</sub></td>
    <td align="center"><sub>Notas</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/ai_enrichment.png" width="220" alt="Enriquecimiento con IA"/></td>
    <td><img src="docs/screenshots/tasks.png" width="220" alt="Tareas"/></td>
    <td><img src="docs/screenshots/settings.png" width="220" alt="Ajustes"/></td>
    <td><img src="docs/screenshots/profile.png" width="220" alt="Perfil"/></td>
  </tr>
  <tr>
    <td align="center"><sub>Enriquecimiento con IA</sub></td>
    <td align="center"><sub>Tareas</sub></td>
    <td align="center"><sub>Ajustes</sub></td>
    <td align="center"><sub>Perfil</sub></td>
  </tr>
</table>

## Funcionalidades

**Autenticación real**
Registro e inicio de sesión con Firebase Authentication (correo/contraseña e inicio de sesión con Google mediante Credential Manager), sesión persistente, cierre de sesión y perfil de usuario con foto de la cuenta de Google cuando está disponible.

**Notas inteligentes**
Creación, edición, eliminación y búsqueda de notas. Un botón de enriquecimiento envía el contenido a Google Gemini y recibe de vuelta un resumen, una categoría y etiquetas generadas automáticamente, siempre en español.

**Tareas**
Creación de tareas con prioridad (baja, media, alta) y fecha límite, alternancia entre pendiente y completada, eliminación, y recordatorios automáticos de tareas próximas a vencer mediante WorkManager.

**Panel de inicio reactivo**
Estadísticas reales (notas totales, tareas pendientes, completadas, notas de la última semana) recalculadas en tiempo real a partir de la base de datos local, sin ningún valor fijo en el código.

**Búsqueda**
Búsqueda de texto completo sobre título, contenido, categoría y etiquetas de las notas, con resultados en tiempo real conforme el usuario escribe.

**Asistente de IA**
Pantalla dedicada para resumir cualquier texto libre usando Gemini, útil más allá de las notas guardadas.

**Sincronización en segundo plano**
Las notas y tareas se guardan primero en la base de datos local (Room) y un `Worker` periódico las sincroniza hacia Cloud Firestore en cuanto hay conexión, siguiendo el patrón _offline-first_: la aplicación es completamente utilizable sin conexión a internet.

**Notificaciones**
Notificaciones locales de tareas próximas a vencer y resúmenes de IA generados en segundo plano, además de integración con Firebase Cloud Messaging, organizadas en canales diferenciados y respetando el permiso de notificaciones de Android 13 en adelante.

**Personalización**
Selección de tema claro, oscuro o según el sistema, con soporte de color dinámico en Android 12 y versiones posteriores.

## Arquitectura

El proyecto sigue **Clean Architecture** combinada con el patrón **MVVM**, dividido en módulos Gradle independientes para forzar en tiempo de compilación la regla de dependencias: ninguna capa interna conoce a las externas, y el dominio no depende de Android.

```
Jetpack Compose  →  ViewModel (StateFlow)  →  UseCase  →  Repository  →  Room (fuente de verdad)
                                                                    ↘  Firebase / Gemini (con conexión)
```

Cada pantalla expone un único `StateFlow<UiState>` inmutable desde su `ViewModel`; la interfaz es una función pura de ese estado, con manejo explícito de los casos de carga, vacío, error y éxito.

## Stack tecnológico

| Categoría                 | Tecnología                                     |
| ------------------------- | ---------------------------------------------- |
| Lenguaje                  | Kotlin                                         |
| Interfaz                  | Jetpack Compose, Material Design 3             |
| Navegación                | Navigation Compose                             |
| Inyección de dependencias | Hilt                                           |
| Concurrencia              | Kotlin Coroutines, Flow / StateFlow            |
| Persistencia local        | Room                                           |
| Preferencias              | DataStore                                      |
| Trabajo en segundo plano  | WorkManager                                    |
| Autenticación             | Firebase Authentication, Credential Manager    |
| Backend en la nube        | Cloud Firestore, Firebase Cloud Messaging      |
| Red                       | Retrofit, OkHttp, kotlinx.serialization        |
| Inteligencia artificial   | API de Google Gemini                           |
| Almacenamiento seguro     | EncryptedSharedPreferences                     |
| Carga de imágenes         | Coil                                           |
| Pruebas                   | JUnit, MockK, Turbine, kotlinx-coroutines-test |

## Estructura del proyecto

El repositorio está organizado en 17 módulos Gradle:

```
:app                    Punto de entrada, navegación raíz, Application, WorkManager, FCM
:domain                 Entidades, contratos de repositorio y casos de uso (Kotlin puro)
:data                   Implementaciones de repositorio: Room, Firebase Auth, Firestore, Gemini

:core:common            Result, dispatchers, TimeProvider, utilidades transversales
:core:designsystem      Tema Material 3 y componentes de Compose reutilizables
:core:database          Room: entidades, DAOs, converters y base de datos
:core:network           Retrofit/OkHttp y el cliente de la API de Gemini
:core:security           Almacenamiento cifrado de credenciales

:feature:auth           Inicio de sesión y registro
:feature:home            Panel de inicio con estadísticas reales
:feature:notes           Notas: creación, edición, búsqueda y enriquecimiento con IA
:feature:tasks           Tareas: creación, prioridad, fecha límite y estado
:feature:aiassistant     Asistente de IA para resumir texto libre
:feature:search          Búsqueda sobre los datos locales
:feature:profile         Perfil de usuario y cierre de sesión
:feature:settings        Apariencia y preferencias
```

## Puesta en marcha

El proyecto requiere un proyecto propio de Firebase para compilar el módulo `:app`, ya que este aplica el plugin `google-services`.

### 1. Configurar Firebase

1. Crea un proyecto en [Firebase Console](https://console.firebase.google.com).
2. Agrega una aplicación Android con el paquete `com.ailifeos.app`.
3. Habilita los proveedores **Email/Password** y **Google** en _Authentication → Sign-in method_.
4. Registra la huella SHA-1 de tu entorno de desarrollo en la configuración de la app Android del proyecto (necesaria para el inicio de sesión con Google).
5. Descarga el archivo `google-services.json` real y colócalo en `app/google-services.json`. Existe una plantilla de referencia en `app/google-services.json.example`.

### 2. Configurar la clave de Gemini

Obtén una clave de API en [Google AI Studio](https://aistudio.google.com/app/apikey) y agrégala a `local.properties`:

```properties
GEMINI_API_KEY=tu_clave_aqui
```

Sin esta clave, el Asistente de IA reporta explícitamente el estado "no disponible" en lugar de simular una respuesta.

### 3. Compilar y ejecutar

Abre el proyecto en Android Studio, deja que Gradle sincronice y ejecuta la configuración `app` en un emulador o dispositivo físico con Android 8.0 (API 26) o superior.

## Seguridad

- Ninguna clave, token o credencial vive en el código fuente ni en el control de versiones.
- La clave de Gemini se lee exclusivamente desde `local.properties` en tiempo de compilación mediante `BuildConfig`; nunca se solicita ni se almacena una clave personal del usuario final.
- El encabezado de autenticación de las llamadas a Gemini se omite explícitamente de los registros de red.
- `google-services.json` y `local.properties` están excluidos mediante `.gitignore`.

## Pruebas

El proyecto incluye pruebas unitarias sobre la capa de dominio, los repositorios y los `ViewModel` usando JUnit, MockK y Turbine. Para ejecutarlas:

```bash
./gradlew testDebugUnitTest
```

## Estado del proyecto

| Área                                                        | Estado        |
| ----------------------------------------------------------- | ------------- |
| Arquitectura modular (17 módulos)                           | Completo      |
| Autenticación (correo/contraseña y Google)                  | Completo      |
| Persistencia offline-first (Room)                           | Completo      |
| Integración con Google Gemini                               | Completo      |
| Sincronización en segundo plano (WorkManager + Firestore)   | Completo      |
| Notificaciones locales y remotas (FCM)                      | Completo      |
| Sistema de diseño propio (Jetpack Compose)                  | Completo      |
| Pruebas unitarias                                           | Base incluida |
| Preparación para Play Store (icono, ProGuard, minificación) | Configurado   |

## Autor

**Ower Frank Lopez Arela**
Universidad Nacional de San Agustín de Arequipa — Ingeniería de Sistemas
