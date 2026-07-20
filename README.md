# AI Life OS

### Your Smart Personal Second Brain

AI Life OS is a native Android application that centralizes personal notes and tasks, and uses real artificial intelligence (Google Gemini) to summarize, classify, and tag them automatically. It is built as a complete commercial product, with no mocked data, no placeholder screens, and no laboratory shortcuts, relying on a professional-grade modular architecture.

Final project for the **Advanced Development on New Platforms** course, National University of San Agustín de Arequipa.

---

## Table of Contents

- [Overview](#overview)
- [Screenshots](#screenshots)
- [Core Features](#core-features)
- [Architecture & Design Patterns](#architecture--design-patterns)
- [Offline-First Strategy & Synchronization](#offline-first-strategy--synchronization)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Performance & Optimization](#performance--optimization)
- [Getting Started](#getting-started)
- [Security](#security)
- [Testing Strategy](#testing-strategy)
- [Project Status](#project-status)
- [Author](#author)

---

## Overview

Personal information, ideas, meeting notes, and pending tasks often scatter across too many applications and lose value without effective organization. AI Life OS solves this problem by centralizing the capture of notes and tasks in one place and delegating repetitive classification and summarization tasks to an advanced language model. This way, the user focuses solely on capturing valuable information.

The project demonstrates a software engineering approach applied to mobile platforms, implementing real authentication, immutable local persistence, cloud synchronization via background queues, and real AI processing, all rigorously verified on physical devices.

## Screenshots

<table>
  <tr>
    <td><img src="docs/screenshots/welcome.png" width="220" alt="Welcome Screen"/></td>
    <td><img src="docs/screenshots/login.png" width="220" alt="Login Screen"/></td>
    <td><img src="docs/screenshots/home.png" width="220" alt="Home Dashboard"/></td>
    <td><img src="docs/screenshots/notes.png" width="220" alt="Notes List"/></td>
  </tr>
  <tr>
    <td align="center"><sub>Welcome</sub></td>
    <td align="center"><sub>Login</sub></td>
    <td align="center"><sub>Home Dashboard</sub></td>
    <td align="center"><sub>Notes</sub></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/ai_enrichment.png" width="220" alt="AI Enrichment"/></td>
    <td><img src="docs/screenshots/tasks.png" width="220" alt="Tasks"/></td>
    <td><img src="docs/screenshots/settings.png" width="220" alt="Settings"/></td>
    <td><img src="docs/screenshots/profile.png" width="220" alt="Profile"/></td>
  </tr>
  <tr>
    <td align="center"><sub>AI Enrichment</sub></td>
    <td align="center"><sub>Tasks</sub></td>
    <td align="center"><sub>Settings</sub></td>
    <td align="center"><sub>Profile</sub></td>
  </tr>
</table>

## Core Features

**Robust Authentication & Session Management**
Registration and login integrated with Firebase Authentication. Supports email/password authentication and Google credentials via Credential Manager. Includes persistent sessions, controlled logout, and user profile management syncing identity metadata.

**Smart Notes with AI Assistance**
Engine for creating, editing, and searching notes. An enrichment service sends raw text to Google Gemini and returns a structured model with a synthesized summary, semantic category, and contextual tags.

**Reactive Task Management**
Task manager with priority definition (low, medium, high) and deadline control. Allows state transitions (pending to completed), and schedules precise OS-level alarms and reminders via WorkManager.

**Reactive Dashboard**
Metrics dashboard (total notes, pending tasks, completed tasks, recent activity) calculated asynchronously in real-time by observing reactive flows from the local database (Room). No value is static or derived in-memory.

**Local Full-Text Search**
Asynchronous search engine that performs queries across title, content, category, and tag fields, returning immediate data flows without blocking the main UI thread.

**Background Synchronization**
Implementation of the offline-first pattern. Entities are immediately stored in the local SQLite storage. A deferred worker asynchronously synchronizes differences to Cloud Firestore when network conditions are optimal.

**Local Notification System**
Generation of system notifications organized by differentiated channels (synchronization, reminders, artificial intelligence), complying with the latest granular permission policies introduced in Android 13.

## Architecture & Design Patterns

The project implements **Clean Architecture** structured across multiple Gradle modules. This segregation enforces strict architectural boundaries at compile time.

**Strict Dependency Rule**
Presentation (feature) and data access (data) modules depend exclusively on domain (domain) and core (core) modules. Business logic is completely agnostic to the Android framework.

**Unidirectional Data Flow (UDF)**
Communication between the UI layer and presentation logic follows a strict UDF pattern:
```
Jetpack Compose  ->  Action / Intent  ->  ViewModel  ->  UseCase  ->  Repository  ->  Local Database (Room)
Jetpack Compose  <-  StateFlow<UiState>  <-  ViewModel
```
Each screen consumes a single immutable `StateFlow<UiState>`. User events flow in a single direction, guaranteeing a predictable and highly testable state.

**Dependency Injection (DI)**
Component lifecycles are centrally managed using Hilt (based on Dagger). Components are defined with specific scopes (SingletonComponent, ViewModelComponent) to prevent memory leaks and promote modularity.

## Offline-First Strategy & Synchronization

The application is designed to operate with zero latency for the user.

1. **Single Source of Truth (SSOT)**: The local database (Room) is the only direct data provider for the graphical interface.
2. **Asynchronous Mutations**: Writes are saved locally with a timestamp and a client-generated UUID. Entities feature a state flag indicating whether they have been synchronized.
3. **Deferred Reconciliation**: WorkManager is used to orchestrate background jobs (SyncWorker). When the device regains internet connection, the worker reads all pending transactions, applies writes via transactions to Firebase Firestore, and finally marks the local records as successfully synchronized.

## Tech Stack

| Category                  | Technology                                   |
| -------------------------- | -------------------------------------------- |
| Language                   | Kotlin                                       |
| Interface & UI             | Jetpack Compose, Material Design 3           |
| Navigation                 | Navigation Compose                           |
| Dependency Injection       | Hilt, Dagger                                 |
| Concurrency                | Kotlin Coroutines, Flow / StateFlow          |
| Local Persistence          | Room SQLite Database                         |
| Key-Value Storage          | DataStore Preferences                        |
| Background Jobs            | WorkManager                                  |
| Identity Management        | Firebase Authentication, Credential Manager  |
| Cloud Backend              | Cloud Firestore, Firebase Cloud Messaging    |
| Network & API              | Retrofit, OkHttp, kotlinx.serialization      |
| Artificial Intelligence    | Google Gemini SDK                            |
| Security                   | EncryptedSharedPreferences, Android Keystore |
| Image Management           | Coil Compose                                 |
| Testing                    | JUnit 4, MockK, Turbine, coroutines-test     |

## Project Structure

The repository is organized into 17 Gradle modules optimized for parallel building and caching:

```
:app                    Entry point, base manifest, WorkManager, Firebase, main DI.
:domain                 Pure business logic. Entities, repository interfaces, and Use Cases.
:data                   Concrete repository implementations, Room DAOs, Firestore.

:core:common            Common structures (Result, TimeProvider, Hilt Dispatchers).
:core:designsystem      Visual tokens, base theme (Material 3), and atomic Compose components.
:core:database          Centralized Room database configuration, migrations.
:core:network           Base HTTP client, OkHttp interceptors, and Retrofit adapters.
:core:security          Encrypted storage containers (MasterKey).

:feature:auth           Presentation domain: Login and registration.
:feature:home           Presentation domain: Metrics dashboard and main board.
:feature:notes          Presentation domain: Interactive notes editor, search, and AI integration.
:feature:tasks          Presentation domain: Tasks, prioritization, and deadline indicators.
:feature:aiassistant    Presentation domain: Conversational module / generic Gemini synthesizer.
:feature:search         Presentation domain: Query engine over aggregated data.
:feature:profile        Presentation domain: Identity and session administration panel.
:feature:settings       Presentation domain: Global application and UI preferences.
```

## Performance & Optimization

- **Granular Modularization**: Allows Gradle to maximize parallelism during the compilation phase and avoid unnecessary rebuilds by leveraging the build cache.
- **Recomposition Reduction**: Performance optimization in Jetpack Compose by ensuring state classes maintain strict immutability and correctly utilizing constructors like `remember` and `Lazy` lists.
- **R8 and Minification**: Strict obfuscation and code shrinking configuration (`minifyEnabled true`) in release profiles to discard unused dependencies and optimize the final APK/AAB bundle size.
- **Shared Flows and Debouncing**: Local queries over Room utilize coroutine operators (`distinctUntilChanged`) to avoid emitting superfluous events to the UI.

## Getting Started

The project requires Firebase configuration injection during compilation due to the `google-services` plugin.

### 1. Set Up Firebase Cloud Environment

1. Create a project in the [Firebase Console](https://console.firebase.google.com).
2. Add an Android app associating the package name `com.ailifeos.app`.
3. Enable authentication with **Email/Password** and the **Google** provider.
4. Extract the local development SHA-1 certificate (via the Gradle `signingReport` task) and add it to the Firebase parameters.
5. Download the generated `google-services.json` cryptographic file and place it in the root directory of the `app/` module. (Use `app/google-services.json.example` as a reference).

### 2. Supply Artificial Intelligence Credentials

Generate a valid API key via [Google AI Studio](https://aistudio.google.com/app/apikey). Insert it into the local build environment variables file `local.properties`:

```properties
GEMINI_API_KEY=your_private_api_key
```

In the absence of the variable, the dependency injector will provide a blank dummy provider, and the assistant will report a transparent inactive state to the user.

### 3. Build Artifacts

Sync the Gradle scripts with Android Studio (Ladybug or later version) and build the development variant targeting an environment with API 26 as a minimum.

## Security

- **Secret Segregation**: API keys or certificates are not part of version control. The `local.properties` and `google-services.json` files are excluded.
- **Compile-Time Injection**: The `GEMINI_API_KEY` constant is transferred to a static variable injected via `BuildConfig`. Additionally, the Android protected hardware keystore (`EncryptedSharedPreferences`) is used to store sensitive configurations at runtime.
- **Interceptor Sanitization**: Headers carrying credentials or authorization metadata are explicitly masked in the OkHttp network logs and registries.

## Testing Strategy

A testing model is applied primarily focused on isolating critical logic and ensuring the integrity of the presentation logic.

- **Domain and Use Case Unit Tests**: Verification of base business rules using JUnit 4.
- **Advanced Mocking**: Injection of test doubles via MockK over repository interfaces to emulate successful responses or asynchronous errors.
- **Flow Validation (Turbine)**: Direct assertions on event emission along `StateFlow` and asynchronous conduits managed by ViewModels, utilizing libraries like `Turbine` and `kotlinx-coroutines-test`.

To run the integrated test suites:

```bash
./gradlew testDebugUnitTest
```

## Project Status

| Architectural Component                                    | Maturity Level |
| ---------------------------------------------------------- | -------------- |
| Modular architecture (17 cohesive modules)                 | Complete       |
| Authentication Infrastructure (Email / Google)             | Complete       |
| Reactive local relational persistence (Room)               | Complete       |
| Gemini foundational model integration middleware           | Complete       |
| Transactional asynchronous synchronization (WorkManager)   | Complete       |
| Adaptive local notification generator system               | Complete       |
| Design system (Tokens and Compose Components)              | Complete       |
| Unit testing suite on domain layer                         | Implemented    |
| Distribution and integration configuration (Release)       | Configured     |

## Author

**Ower Frank Lopez Arela**
National University of San Agustín de Arequipa
Systems Engineering
