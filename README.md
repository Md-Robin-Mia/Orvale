# Orvale — Android (Jetpack Compose)

Native Android application for Orvale, rewritten from the original TanStack Start React project into Kotlin, Jetpack Compose, and Material 3.

## Features

- **Home**: Company hero with animated Orvale Play card (pulsing radial aura, rotating hexagonal prism, and live equalizer bars), product grid, Orvale values strip, circuit-traced Orvale Play spotlight, feature highlights, audience strip, and download CTA band.
- **Products & Product Detail**: Browse the Orvale product catalog (`Orvale Play`) and open detailed product pages with status badges, platform info, highlights, and download navigation.
- **Download Center**: View APK build details (architecture, version, file size), copy the SHA-256 checksum to clipboard, verify local APK files on-device via `MessageDigest` SHA-256 computation, and review compatibility and install steps.
- **Theme Persistence**: Light and dark Material 3 themes matching the Orvale palette (`Inter` & `Inter Tight` typography), persisted with Jetpack DataStore Preferences.
- **Adaptive Layout**: Supports Compact phones (`NavigationBar`) and Medium/Expanded tablets (`NavigationRail` and multi-column grids).

## Build

```bash
./gradlew assembleDebug
```
