# 📋 Community Board

A native Android app for browsing and saving community posts — built with **Jetpack Compose** and modern Android architecture.

> A practice project covering Navigation 3, Retrofit, Room, ViewModel, and StateFlow end-to-end.

---

## 📱 Screenshots

| Feed                           | Saved                           | Post Detail                        |
|--------------------------------|---------------------------------|------------------------------------|
| ![Feed](screenshots/feed.png)I | ![Saved](screenshots/saved.png) | ![Detail](screenshots/details.png) |
    
---

## ✨ Features

- 📰 **Browse Posts** — Fetches posts from a remote API and displays them in a scrollable feed
- 🔖 **Save Posts** — Bookmark any post to read later, stored locally on-device
- 🗑️ **Unsave Posts** — Remove posts from your saved list from the detail screen
- 📄 **Post Detail** — View the full content of any post
- ⚡ **Offline Saved Posts** — Saved posts are available without an internet connection
- 🔄 **Error Retry** — Automatic retry button when network requests fail

---

## 🏗️ Architecture

This project follows **MVVM (Model-View-ViewModel)** with a clean **Repository pattern**.

```
UI Layer
  └── Screens (Stateless Composables)
  └── ViewModels (StateFlow + UiState)

Domain Layer
  └── PostRepository (Interface)

Data Layer
  └── PostRepositoryImpl
        ├── Remote: Retrofit → DummyJSON API
        └── Local:  Room → SQLite Database
```

### Data Flow

```
API (Retrofit)
      ↓
PostRepositoryImpl   ←→   Room DB (saved posts)
      ↓
  ViewModel
      ↓
  UI Screen
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Jetpack Compose** | Declarative UI |
| **Navigation 3** | Type-safe multi-screen navigation |
| **Retrofit** | Network requests |
| **Gson** | JSON parsing |
| **Room** | Local database for saved posts |
| **ViewModel** | UI state management |
| **StateFlow** | Reactive state streams |
| **Kotlin Coroutines** | Async operations |

---

## 📁 Project Structure

```
com.example.communityboard
│
├── data/
│   ├── local/
│   │   ├── model/PostEntity.kt        # Room entity
│   │   ├── dao/PostDao.kt             # Room DAO
│   │   └── AppDatabase.kt             # Room database
│   ├── remote/
│   │   ├── model/NetworkPost.kt       # API model + toEntity() mapper
│   │   ├── service/ApiService.kt      # Retrofit endpoints
│   │   └── RetrofitClient.kt          # Retrofit singleton
│   └── repository/
│       ├── PostRepository.kt          # Interface
│       └── PostRepositoryImpl.kt      # Implementation
│
├── ui/
│   ├── screens/
│   │   ├── FeedScreen.kt
│   │   ├── SavedScreen.kt
│   │   └── PostDetailsScreen.kt
│   ├── viewmodel/
│   │   ├── FeedViewModel.kt
│   │   ├── SavedViewModel.kt
│   │   └── PostDetailsViewModel.kt
│   └── state/
│       ├── FeedUiState.kt
│       ├── SavedUiState.kt
│       └── PostDetailsState.kt
│
├── navigation/
│   ├── NavRoot.kt                     # Navigation host
│   ├── Route.kt                       # Typed routes
│   ├── BottomNavBar.kt
│   └── Navigator.kt
│
├── AppContainer.kt                    # Manual DI
├── MyApp.kt                           # Application class
└── MainActivity.kt
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- Android SDK 26+
- Internet connection (for the feed)

### Run the App

1. Clone the repository
```bash
git clone https://github.com/yourusername/community-board.git
```

2. Open in Android Studio

3. Run on a device or emulator (API 26+)

> **Note:** The app uses [DummyJSON](https://dummyjson.com/) as the remote API. No API key required.

---

## 🔑 Key Implementation Decisions

### Separate Network and Local Models
`NetworkPost` (from API) and `PostEntity` (Room) are kept separate with a `toEntity()` mapper. This prevents tight coupling between the remote and local layers.

### Stateless Composables
All screens are stateless — they only receive data and emit events. The ViewModel owns all state. This makes screens fully previewable and testable in isolation.

### Manual Dependency Injection
Dependencies are wired manually via `AppContainer` and initialized once in `MyApp`. No Hilt or Dagger — keeping it simple for a practice project.

### Interface-based Repository
`FeedViewModel` depends on `PostRepository` (interface), not `PostRepositoryImpl`. This decouples the ViewModel from data source details.

---

## 📌 What I Learned

- Implementing **MVVM + Repository pattern** from scratch
- Difference between **NetworkPost** (remote DTO) and **PostEntity** (local DB model)
- Using **StateFlow** to manage Loading / Success / Error UI states
- Setting up **Room DB** with DAO, Entity, and Database class
- Type-safe navigation with **Navigation 3** and `@Serializable` routes
- Wiring everything together without dependency injection frameworks
- Debugging network issues on Android (ISP blocking, IPv6, TLS)

---
