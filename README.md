# Modular Architecture App Assignment

A **modular Android app** built with **Jetpack Compose**, **Hilt**, **Coroutines** following modern Android development best practices.

The app displays a list of users fetched from a sample REST API and allows viewing user details in a dedicated screen.

---

##  Demo Video

> ▶️ Watch the demo video here:  
> https://github.com/amol-patil09/ModularAppAssignment/blob/main/docs/demo.mp4

---

##  Features

- Fetches user list from API (`https://fake-json-api.mock.beeceptor.com/users`)
- Includes **unit tests** for ViewModels, Repositories, and UseCases

---

##  Technologies Used

| Layer | Technology / Library | Purpose |
|-------|----------------------|----------|
| **UI** | [Jetpack Compose](https://developer.android.com/jetpack/compose) | Declarative UI |
| **DI** | [Hilt](https://developer.android.com/training/dependency-injection/hilt-android) | Dependency injection |
| **Async / State** | [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html), `StateFlow` | Async + Reactive State |
| **Network** | [Retrofit](https://square.github.io/retrofit/) + Gson Converter | REST API calls |
| **Image Loading** | [Coil Compose](https://coil-kt.github.io/coil/compose/) | Load user photos |
| **Architecture** | Clean Modular Architecture | Separation of concerns |
| **Testing** | JUnit4, Mockito, Coroutine Test | Unit testing for core and feature modules |
| **Navigation** | [Compose Navigation](https://developer.android.com/jetpack/compose/navigation) | In-app navigation |

---