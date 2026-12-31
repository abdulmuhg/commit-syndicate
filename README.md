# Commit Syndicate

A self-ordering menu app for restaurants, written once in Kotlin and Compose Multiplatform and run on **Android, iOS and the web (Kotlin/Wasm)**. Diners browse the menu by category, search it, build a cart and confirm an order.

Built in two days as a hackathon project in May 2025. [Open the web build](https://commit-syndicate-hack.vercel.app).

![Kotlin](https://img.shields.io/badge/Kotlin-2.1-7F52FF?logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.8-4285F4?logo=jetpackcompose&logoColor=white)
![Targets](https://img.shields.io/badge/targets-Android%20%C2%B7%20iOS%20%C2%B7%20Web-brightgreen)

<!-- Screenshot: add one image of the menu next to the cart, ideally the web build and a phone side by side. -->

## Features

- **Menu by category** in a navigation drawer, with a "For you" view of trending items
- **Search** across item names and descriptions as you type
- **Cart** with quantity controls, subtotal, 10% tax and total
- **Order confirmation** screen, with snackbar feedback when items are added
- **One shared UI** for all three platforms: every screen lives in `commonMain`

## How it's built

```
composeApp/src/
├── commonMain/      Shared UI and logic (all screens, state, models, theme)
│   ├── ui/screens/      HomeScreen, CartScreen, OrderConfirmationScreen
│   ├── component/       Menu item card, drawer items, menu content
│   ├── state/           CartState, SnackbarState
│   └── model/           MenuItem, CartItem, NavigationItem
├── androidMain/     MainActivity entry point
├── iosMain/         MainViewController for the SwiftUI host in /iosApp
└── wasmJsMain/      Browser entry point and index.html
```

State is plain Compose state hoisted into small state holders (`CartState`, `SnackbarState`), and navigation is a simple `Screen` enum. The menu is static sample data, so the app runs with no backend.

## Running it

| Target | How |
| --- | --- |
| Web | `./gradlew :composeApp:wasmJsBrowserDevelopmentRun` |
| Android | Run the `composeApp` configuration in Android Studio, or `./gradlew :composeApp:installDebug` |
| iOS | Open `iosApp/iosApp.xcodeproj` in Xcode and run (macOS only) |

## Tech stack

Kotlin 2.1 · Compose Multiplatform 1.8 · Material 3 · Kotlin/Wasm · Android Gradle Plugin 8.7

## Status

A hackathon prototype: the menu is hard-coded and orders aren't sent anywhere.
