# AI Life OS

### Tu segundo cerebro inteligente personal

AI Life OS es una aplicación Android nativa que centraliza notas y tareas personales y utiliza inteligencia artificial real (Google Gemini) para resumirlas, clasificarlas y etiquetarlas automáticamente. Está construida como un producto comercial completo, sin datos simulados, sin pantallas de relleno y sin atajos de laboratorio, sobre una arquitectura modular de nivel profesional.

---

## Tabla de contenidos

- [Visión general](#visión-general)
- [Capturas de pantalla](#capturas-de-pantalla)
- [Funcionalidades principales](#funcionalidades-principales)
- [Arquitectura y Patrones de Diseño](#arquitectura-y-patrones-de-diseño)
- [Estrategia Offline-First y Sincronización](#estrategia-offline-first-y-sincronización)
- [Stack tecnológico](#stack-tecnológico)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Rendimiento y Optimización](#rendimiento-y-optimización)
- [Puesta en marcha](#puesta-en-marcha)
- [Seguridad](#seguridad)
- [Estrategia de Pruebas](#estrategia-de-pruebas)
- [Estado del proyecto](#estado-del-proyecto)
- [Autor](#autor)

---

## Visión general

La información personal, ideas, apuntes de reuniones, pendientes, suele dispersarse entre demasiadas aplicaciones y pierde valor cuando no existe una organizacion efectiva. AI Life OS resuelve este problema centralizando la captura de notas y tareas en un solo lugar y delegando en un modelo de lenguaje avanzado las tareas repetitivas de clasificación y resumen. De esta manera, el usuario se concentra únicamente en el ingreso de informacion de valor.

El proyecto demuestra un enfoque de ingenieria de software aplicado a plataformas móviles, implementando autenticación real, persistencia local inmutable, sincronización en la nube mediante colas en segundo plano, y procesamiento con IA real, verificado rigurosamente en dispositivos fisicos.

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

## Funcionalidades principales

**Autenticación robusta y gestión de sesiones**
Registro e inicio de sesión integrando Firebase Authentication. Soporta autenticación mediante correo electronico y credenciales de Google utilizando Credential Manager. Incluye sesion persistente, cierre de sesion controlado y gestion del perfil de usuario, sincronizando metadatos de identidad.

**Notas inteligentes con asistencia de IA**
Motor de creación, edición y búsqueda de notas. Un servicio de enriquecimiento envia el texto sin formato a Google Gemini y retorna un modelo estructurado con un resumen sintetizado, categoría semantica y etiquetas contextuales.

**Gestión de tareas reactiva**
Administrador de tareas con definicion de prioridad (baja, media, alta) y control de plazos (fecha límite). Permite la transición de estados (pendiente a completada), y programa alarmas y recordatorios precisos en el sistema operativo Android mediante WorkManager.

**Panel de inicio reactivo (Dashboard)**
Panel de métricas (notas totales, tareas pendientes, tareas completadas, actividad reciente) calculadas de forma asincrona y en tiempo real observando flujos reactivos desde la base de datos local (Room). Ningun valor es estático o derivado en memoria.

**Búsqueda local de texto completo**
Motor de búsqueda asíncrono que realiza consultas sobre campos de titulo, contenido, categorias y etiquetas, retornando flujos de datos inmediatos sin bloquear el hilo principal de la interfaz grafica.

**Sincronizacion en segundo plano**
Implementacion del patron offline-first. Las entidades se almacenan inmediatamente en almacenamiento SQLite local. Un worker diferido sincroniza asincronamente las diferencias hacia Cloud Firestore cuando las condiciones de red son optimas.

**Sistema de notificaciones locales**
Generacion de notificaciones del sistema organizadas por canales diferenciados (sincronizacion, recordatorios, inteligencia artificial), cumpliendo con las ultimas politicas de permisos granulares introducidas en Android 13.

## Arquitectura y Patrones de Diseño

El proyecto implementa **Clean Architecture** estructurada en multiples modulos de Gradle. Esta segregación impone límites arquitectónicos estrictos en tiempo de compilación.

**Regla de Dependencia Estricta**
Los modulos de presentacion (feature) y acceso a datos (data) dependen unicamente de los modulos de dominio (domain) y nucleo (core). La logica de negocio es agnostica al framework de Android.

**Flujo de Datos Unidireccional (UDF)**
La comunicacion entre la capa de interfaz grafica y la logica de presentacion sigue un patron UDF estricto:

```
Jetpack Compose  ->  Action / Intent  ->  ViewModel  ->  UseCase  ->  Repository  ->  Local Database (Room)
Jetpack Compose  <-  StateFlow<UiState>  <-  ViewModel
```

Cada pantalla consume un unico flujo inmutable `StateFlow<UiState>`. Los eventos de usuario fluyen en una sola direccion, garantizando un estado predecible y altamente comprobable.

**Inyección de Dependencias (DI)**
El ciclo de vida de los componentes se administra de forma centralizada mediante Hilt (basado en Dagger). Se definen componentes con alcances especificos (SingletonComponent, ViewModelComponent) para evitar fugas de memoria y favorecer la modularidad.

## Estrategia Offline-First y Sincronización

La aplicacion esta diseñada para operar con latencia cero frente al usuario.

1. **Unica Fuente de Verdad (Single Source of Truth)**: La base de datos local (Room) es el unico proveedor directo de datos para la interfaz grafica.
2. **Mutaciones Asíncronas**: Las escrituras se guardan localmente con una marca de tiempo y un identificador UUID generado por el cliente. Las entidades tienen una bandera de estado indicando si han sido sincronizadas.
3. **Reconciliacion Diferida**: Se utiliza WorkManager para orquestar trabajos en segundo plano (SyncWorker). Cuando el dispositivo recupera conexion a internet, el trabajador lee todas las transacciones pendientes, aplica las escrituras mediante transacciones a Firebase Firestore, y finalmente marca los registros locales como sincronizados de forma exitosa.

## Stack tecnológico

| Categoría                  | Tecnología                                   |
| -------------------------- | -------------------------------------------- |
| Lenguaje                   | Kotlin                                       |
| Interfaz y UI              | Jetpack Compose, Material Design 3           |
| Navegación                 | Navigation Compose                           |
| Inyección de dependencias  | Hilt, Dagger                                 |
| Concurrencia               | Kotlin Coroutines, Flow / StateFlow          |
| Persistencia local         | Room SQLite Database                         |
| Almacenamiento clave-valor | DataStore Preferences                        |
| Trabajos asíncronos        | WorkManager                                  |
| Gestión de Identidad       | Firebase Authentication, Credential Manager  |
| Cloud Backend              | Cloud Firestore, Firebase Cloud Messaging    |
| Red y API                  | Retrofit, OkHttp, kotlinx.serialization      |
| Inteligencia artificial    | Google Gemini SDK                            |
| Seguridad                  | EncryptedSharedPreferences, Keystore Android |
| Gestión de imágenes        | Coil Compose                                 |
| Testing                    | JUnit 4, MockK, Turbine, coroutines-test     |

## Estructura del proyecto

El repositorio está organizado en 17 módulos Gradle optimizados para cache y construccion paralela:

```
:app                    Punto de entrada, manifiesto base, WorkManager, Firebase, DI principal.
:domain                 Logica de negocio pura. Entidades, interfaces de repositorios y Casos de Uso.
:data                   Implementaciones concretas de repositorios, DAOs de Room, Firestore.

:core:common            Estructuras comunes (Result, TimeProvider, Dispatchers Hilt).
:core:designsystem      Tokens visuales, tematica base (Material 3) y componentes atomicos Compose.
:core:database          Configuracion centralizada de la base de datos Room, migraciones.
:core:network           Cliente HTTP base, interceptores OkHttp y adaptadores Retrofit.
:core:security          Contenedores de almacenamiento cifrado (MasterKey).

:feature:auth           Dominio de presentacion: Inicio de sesion y registro.
:feature:home           Dominio de presentacion: Panel de metricas y tablero principal.
:feature:notes          Dominio de presentacion: Editor interactivo de notas, busqueda e integracion IA.
:feature:tasks          Dominio de presentacion: Tareas, priorizacion e indicadores de fechas.
:feature:aiassistant    Dominio de presentacion: Modulo conversacional/sintetizador generico de Gemini.
:feature:search         Dominio de presentacion: Motor de consultas sobre datos agregados.
:feature:profile        Dominio de presentacion: Panel de administracion de identidad y sesion.
:feature:settings       Dominio de presentacion: Preferencias globales de la aplicacion y UI.
```

## Rendimiento y Optimización

- **Modularizacion granular**: Permite a Gradle maximizar el paralelismo durante la fase de compilación y evitar reconstrucciones innecesarias aprovechando el cache de compilación.
- **Reduccion de recomposiciones**: Optimizacion del rendimiento en Jetpack Compose asegurando que las clases de estado mantengan inmutabilidad estricta y utilizando correctamente constructores como `remember` y listados `Lazy`.
- **R8 y Minificación**: Configuracion estricta de ofuscacion y reduccion de codigo (`minifyEnabled true`) en los perfiles de `release` para descartar dependencias no utilizadas y optimizar el tamaño final del paquete APK/AAB.
- **Flujos compartidos y de-bouncing**: Las busquedas locales sobre Room utilizan operadores de corrutinas (`distinctUntilChanged`) para no emitir eventos superfluos a la interfaz.

## Puesta en marcha

El proyecto requiere la inyección de la configuración de Firebase durante la compilación, debido al plugin `google-services`.

### 1. Configurar entorno en la nube de Firebase

1. Crear un proyecto en [Firebase Console](https://console.firebase.google.com).
2. Agregar una aplicación Android asociando el nombre de paquete `com.ailifeos.app`.
3. Habilitar la autenticación con **Correo/Contraseña** y el proveedor de **Google**.
4. Extraer el certificado SHA-1 de desarrollo local (mediante la tarea Gradle `signingReport`) y agregarlo a los parámetros de Firebase.
5. Descargar el archivo criptografico generado `google-services.json` y ubicarlo en el directorio raíz del módulo `app/`. (Tomar de referencia `app/google-services.json.example`).

### 2. Suministrar credenciales de Inteligencia Artificial

Generar una clave de API valida a través de [Google AI Studio](https://aistudio.google.com/app/apikey). Insertarla en el archivo local de variables del entorno de compilación `local.properties`:

```properties
GEMINI_API_KEY=tu_api_key_privada
```

Ante la ausencia de la variable, el inyector de dependencias inyectará un proveedor ficticio en blanco y el asistente reportará un estado inactivo transparente hacia el usuario.

### 3. Compilación de artefactos

Sincronizar los scripts de Gradle con Android Studio (Ladybug o version posterior) y compilar la variante de desarrollo apuntando hacia un entorno con API 26 como minimo.

## Seguridad

- **Segregación de secretos**: Las claves API o certificados no forman parte del control de versiones. El archivo `local.properties` y `google-services.json` estan excluidos.
- **Inyección en tiempo de compilación**: La constante `GEMINI_API_KEY` se transfiere a una variable estatica inyectada mediante `BuildConfig`. Ademas se utiliza el almacen de hardware protegido de Android (`EncryptedSharedPreferences`) para guardar configuraciones sensibles.
- **Limpieza de interceptores**: Los encabezados que portan credenciales o metadatos de autorizacion son enmascarados explícitamente en el registro y bitacoras de red de OkHttp.

## Estrategia de Pruebas

Se aplica un modelo de testing enfocado primordialmente en aislar la logica critica y asegurar la integridad de la logica de presentacion.

- **Pruebas unitarias de Dominio y Casos de Uso**: Verificacion de las reglas de negocio base mediante JUnit 4.
- **Mocking avanzado**: Inyeccion de dobles de prueba mediante MockK sobre interfaces de repositorios para emular respuestas exitosas o errores asincronos.
- **Validacion de flujos (Turbine)**: Afirmaciones directas sobre la emision de eventos a lo largo de los `StateFlow` y conductos asincronos manejados por los `ViewModel`, empleando bibliotecas como `Turbine` y `kotlinx-coroutines-test`.

Para ejecutar las baterias de prueba integradas:

```bash
./gradlew testDebugUnitTest
```

## Estado del proyecto

| Componente Arquitectónico                                  | Nivel de madurez |
| ---------------------------------------------------------- | ---------------- |
| Arquitectura modular (17 módulos cohesivos)                | Completo         |
| Infraestructura de Autenticación (Email / Google)          | Completo         |
| Persistencia relacional local reactiva (Room)              | Completo         |
| Middleware de integracion con el modelo fundacional Gemini | Completo         |
| Sincronización asíncrona transaccional (WorkManager)       | Completo         |
| Sistema generador de notificaciones locales adaptativas    | Completo         |
| Sistema de diseño (Tokens y Componentes Compose)           | Completo         |
| Batería de pruebas unitarias sobre capa de dominio         | Implementado     |
| Configuracion para distribución e integración (Release)    | Configurado      |

## Autor

**Ower Frank Lopez Arela**
Universidad Nacional de San Agustín de Arequipa — Ingeniería de Sistemas
