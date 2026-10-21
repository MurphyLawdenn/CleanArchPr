# Clean Architecture Products

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-DI-34A853?style=flat-square&logo=google&logoColor=white)
![Retrofit](https://img.shields.io/badge/Retrofit-REST-48B983?style=flat-square)
![Room](https://img.shields.io/badge/Room-cache-3DDC84?style=flat-square&logo=android&logoColor=white)

A product catalog app refactored from a single-layer Retrofit app into **Clean Architecture** with **Hilt** dependency injection. Products come from the [Fake Store API](https://fakestoreapi.com/) and are cached in Room, so the last loaded list is still available offline.

> Lab #7 · Mobile Application Development course. Ukrainian version: [README.uk.md](README.uk.md)

## Architecture

```mermaid
flowchart TB
  subgraph presentation
    UI[ProductListScreen] --> VM[ProductViewModel]
  end
  subgraph domain
    UC1[GetProductsUseCase]
    UC2[GetProductByIdUseCase]
    RI[[ProductRepository interface]]
  end
  subgraph data
    IMPL[ProductRepositoryImpl] --> API[ApiService · Retrofit]
    IMPL --> DAO[(ProductDao · Room)]
  end
  VM --> UC1 & UC2
  UC1 & UC2 --> RI
  IMPL -. implements .-> RI
```

- **domain** has no Android or library dependencies: models, the repository interface and use cases
- **data** implements the repository: fetch from the API, write to Room, fall back to Room when the network fails
- **presentation** is Compose UI + ViewModel; Hilt wires everything in `di/AppModule`

## Tech stack

Kotlin · Jetpack Compose · Material 3 · Hilt · Retrofit + Moshi · OkHttp logging · Room · Coroutines

## Run locally

Open in Android Studio (Iguana or newer), let Gradle sync, run on an emulator or device with API 26+.
