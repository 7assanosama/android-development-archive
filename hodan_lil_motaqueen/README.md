# hodan_lil_motaqueen

## Overview
hodan_lil_motaqueen is a basic Android application with core activities and database handling capabilities. The project demonstrates fundamental Android concepts including activity lifecycle, SQLite database operations, and user interface design.

## Purpose
This project serves as a foundational Android application template demonstrating activity structure, SQLite database management, and basic UI components with Arabic/localized string resources.

## Main Features
- Multiple activities (Splash, Main, Login, Registration, Pose Detection, User Modal)
- SQLite database for data persistence (UserModal with name, email, password)
- YouTube WebView integration with embedded video IDs
- Welcome screen and onboarding flow
- Multi-screen application structure

## Technologies Used
- **Languages**: Kotlin + Java
- **Android Gradle Plugin**: 8.2.1
- **Google Services**: Not configured (no google-services.json in repository)
- **Dependencies**: AndroidX libraries, WebView, SQLite, JSON processing
- **IDE**: Android Studio

## Architecture
Mixed Kotlin/Java architecture with activities for Splash, Main, Login, Registration, Pose Detection, and User Modal. Database handling via DBHandler (SQLiteOpenHelper) with UserModal for data structure. YouTube content loaded via WebView with embedded video IDs similar to Bodyposedetectionapp (shared code patterns expected).

## Requirements
- Android SDK 21+ (minSdk inferred)
- Android SDK 33 (targetSdk)
- Android Studio with Gradle 8.2.1 compatibility
- Kotlin 1.9.22 plugin
- Note: google-services.json not present; Firebase services will not function without configuration

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Place google-services.json in the app module (Firebase required)
4. Build and run on device/emulator

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Known Limitations
- Firebase services not configured (no google-services.json in repository)
- Plaintext password storage in local database (core functionality - documented for awareness)
- Camera permission required for pose detection feature

## License
See LICENSE file for license rights and limitations.