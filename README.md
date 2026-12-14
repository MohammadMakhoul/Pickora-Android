# Pickora

Pickora is a Java/XML Android item-management application built for Project 1.

## 📸 Screenshots

| User Info | Items | Order Summary |
|:---:|:---:|:---:|
| <img src="screenshots/user-info.png" width="250"/> | <img src="screenshots/items.png" width="250"/> | <img src="screenshots/summary.png" width="250"/> |

## 🎬 Demo

<img src="screenshots/demo.gif" width="270"/>

## 📦 Download

Get the latest APK from the [Releases](../../releases) page.

## Features

- Three Android activities: user information, item selection, and order summary.
- Name, email, favorite color, and starting-category selection.
- Four categories with 15 JSON-backed items each.
- A separate locally bundled image for every item.
- Scrollable item list with Add buttons and cart quantities.
- Category switching without losing the current cart.
- Checkout button shown only after at least one item is selected.
- Order summary grouped by category with totals in JOD.
- Explicit Back navigation between screens.

## Categories

- Cars
- Books
- Programming Languages
- Games

## Project structure

- `ui`: Android activities.
- `model`: product and cart-line models.
- `data`: JSON loading and cart state.
- `adapter`: item-list adapter.
- `assets/products.json`: item data and drawable resource names.
- `IMAGE_ATTRIBUTIONS.md`: image source documentation.

## Build

Open the project in Android Studio, or run:

```powershell
.\gradlew.bat assembleDebug
```

The debug APK is generated under `app/build/outputs/apk/debug/`.
