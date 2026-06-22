# GuiAndroid

A high-performance, customizable Android GUI/Launcher.

## Features
- **Extreme Performance**: Built with Jetpack Compose for smooth 120Hz interaction.
- **Ultra Customizable**: Go beyond Pixel 10 limitations with manual accent color overrides and transparency controls.
- **Material You**: Full support for Dynamic Color on Android 12+ (especially Google Pixel devices).
- **Modern Architecture**: MVVM + Clean Architecture with Coroutines and DataStore persistence.

## How to Build & Install
This is a standard Android Gradle project. You can build the APK using the following commands:

### 1. Build Debug APK
```bash
./gradlew assembleDebug
```
The APK will be generated at `app/build/outputs/apk/debug/app-debug.apk`.

### 2. Build Release Bundle (AAB)
```bash
./gradlew bundleRelease
```

### 3. Build & Install Directly
```bash
./gradlew installDebug
```

## Customization
Access settings by tapping the search bar's settings icon (top right). You can customize:
- Grid layout (columns)
- Icon sizing
- Label visibility
- Dynamic vs Custom accent colors
- Background transparency (Glassmorphism effect)
