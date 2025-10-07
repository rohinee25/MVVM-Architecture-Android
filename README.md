# MVVM Architecture Android

This project is a sample application that demonstrates the implementation of the Model-View-ViewModel (MVVM) architecture on Android. It serves as a practical guide for building robust, scalable, and maintainable apps by leveraging modern Android development tools and libraries.

The primary goal of this repository is to showcase best practices in Android development, focusing on a clean and testable architecture.

## App Features

*   **Displays a list of articles:** Fetches news articles from a remote API.
*   **Single Source of Truth:** Uses a repository pattern to abstract data sources.
*   **Dependency Injection:** Manages dependencies efficiently using Dagger Hilt.
*   **Asynchronous Operations:** Handles network requests and data processing using Kotlin Coroutines.

## Architecture

This project follows the official Android-recommended MVVM (Model-View-ViewModel) architecture.

## Tech-Stack & Libraries

This project uses a modern tech stack and popular libraries in the Android ecosystem.

*   **Kotlin:** The official programming language for Android development.
*   **MVVM Architecture:** The core architectural pattern separating UI, business logic, and data.
*   **Kotlin Coroutines:** For managing background threads and simplifying asynchronous code.
*   **Android Jetpack:** A suite of libraries to help developers follow best practices.
    *   **ViewModel:** Stores and manages UI-related data in a lifecycle-conscious way.
    *   **RecyclerView:** For displaying large data sets efficiently.
*   **Retrofit:** A type-safe HTTP client for making network requests.
*   **Dagger Hilt:** A dependency injection library for Android that simplifies DI implementation.
*   **Glide:** A fast and efficient image loading library for Android.

## Project Structure

The project is structured into packages based on functionality to maintain a clean and organized codebase.

```
me.rohinee.mvvm
│
├── data
│   ├── api       # API service interfaces for Retrofit
│   └── model     # Data classes (e.g., Article, Source)
│
├── di# Dagger Hilt modules for dependency injection
│
├── ui
│   ├── main
│   │   ├── adapter # RecyclerView Adapters
│   │   ├── view    # Activities and Fragments
│   │   └── viewmodel # ViewModels for each View
│   └── base        # Base classes
│
└── utils         # Utility classes and helper functions
```

## Getting Started

To run this project, you will need to:

1.  Clone the repository:
    ```kotlin
    git clone https://github.com/your-username/MVVM-Architecture-Android.git
    ```
2.  Open the project in Android Studio.
3.  Build and run the application on an Android device or emulator.
