# Passwordgeneratorandsaver

## Overview
Passwordgeneratorandsaver is an alternative password generator and saver utility for Android. The app provides password generation capabilities with a material design interface.

## Purpose
This project serves as a password generation and management tool for Android devices, demonstrating secure password generation and storage patterns.

## Main Features
- Password generation with customizable options
- Material design user interface
- Password storage within the application
- Generation history

## Technologies Used
- **Language**: Java (with Kotlin libraries)
- **Android Gradle Plugin**: 8.2.2
- **Kotlin Version**: 1.8.0
- **Dependencies**: AndroidX libraries, Material Components
- **IDE**: Android Studio

## Architecture
The app uses Java as the primary language with Kotlin 1.8.0 for certain components, following AGP 8.2.2 configuration. The interface follows material design patterns with password generation and storage capabilities.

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
- Password storage is within the application's private storage

## License
See LICENSE file for license rights and limitations.