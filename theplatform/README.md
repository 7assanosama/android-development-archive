# theplatform

## Overview
theplatform is an Android application demonstrating platform-integrated features and services. The project showcases integrated Android platform features and service configurations.

## Purpose
This project serves as a demonstration of Android platform features and integrated services, providing users with platform-level functionality and settings.

## Main Features
- Platform-integrated features
- Google Services configuration
- Service and activity configurations
- Modern Android development patterns

## Technologies Used
- **Language**: Kotlin
- **Android Gradle Plugin**: Kotlin DSL (build.gradle.kts)
- **Google Services**: Not configured (no google-services.json in repository; plugin removed)
- **Dependencies**: Standard AndroidX libraries
- **IDE**: Android Studio

## Configuration
The project uses Kotlin DSL for its build configuration. The google-services plugin has been removed; it previously required google-services.json for Firebase functionality. Since the plugin is not present, Firebase services will not function.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android SDK (targetSdk inferred)
- Android Studio with Kotlin DSL Gradle compatibility
- Kotlin plugin support
- Note: google-services.json not present; Firebase services will not function without configuration

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device/emulator
- Note: google-services.json not present; Firebase services will not function without configuration

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Notes
- Project uses Kotlin DSL (build.gradle.kts) with pluginManagement
- Google Services plugin has been removed; google-services.json not present
- Repository configuration uses pluginManagement block (newer Gradle pattern)

## Known Limitations
- Firebase configuration not present (google-services.json removed/not configured)
- Kotlin DSL build system may require newer Android Studio version

## License
See LICENSE file for license rights and limitations.