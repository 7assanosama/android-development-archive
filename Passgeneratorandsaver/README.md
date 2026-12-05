# Passgeneratorandsaver

## Overview
Passgeneratorandsaver is a password generation and storage utility for Android. The app generates secure passwords and provides storage capabilities within the application.

## Purpose
This project demonstrates password generation algorithms and secure storage patterns on Android, useful for users needing to generate and manage passwords on their devices.

## Main Features
- Password generation with configurable criteria
- Secure storage within the application
- Material design user interface
- Generation history or favorites

## Technologies Used
- **Languages**: Kotlin + Java
- **Android Gradle Plugin**: 8.2.2
- **Kotlin Version**: 1.8.0
- **Dependencies**: AndroidX libraries, Material Components
- **IDE**: Android Studio

## Architecture
The app likely uses a combination of Kotlin and Java with a focus on password generation algorithms and secure storage implementation. The build configuration uses AGP 8.2.2 with Kotlin 1.8.0.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android Studio with Gradle 8.2.2 compatibility
- Kotlin 1.8.0 plugin

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device/emulator

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Known Limitations
- Version 8.2.2 with Kotlin 1.8.0 (older Kotlin version)
- Storage is within the application scope, not encrypted external storage

## License
See LICENSE file for license rights and limitations.