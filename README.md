# Modular Architecture App

A **modular Android app** built with **Jetpack Compose**, **Hilt**, **Coroutines** following modern Android development best practices.

The app displays a list of users fetched from a sample REST API and allows viewing user details in a dedicated screen.

---

##  Demo Video

> ▶️ Watch the demo video here:
https://github.com/user-attachments/assets/91f3ec5b-8236-4e5f-8eb4-e6829dd0ff48

---

##  Features

- Fetches user list from API (`https://fake-json-api.mock.beeceptor.com/users`)
- Includes **unit tests** for ViewModels, Repositories, and UseCases

---

##  Technologies Used

| Layer | Technology / Library | Purpose |
|-------|----------------------|----------|
| **UI** | Jetpack Compose | Declarative UI |
| **DI** | Hilt | Dependency injection |
| **Async / State** | Kotlin Coroutines |
| **Network** | Retrofit + Gson Converter | REST API calls |
| **Image Loading** | Coil Compose | Load user photos |
| **Architecture** | Clean Modular Architecture | Separation of concerns |
| **Testing** | JUnit4, Mockito, Coroutine Test | Unit testing for core and feature modules |
| **Navigation** | Compose Navigation | In-app navigation |

---
