# Bodyposedetectionapp

## Overview
Bodyposedetectionapp is an Android application that demonstrates pose detection using the device camera, combined with a user authentication system (login/registration) and local database storage.

## Purpose
This project combines pose detection technology with user account management, showcasing camera integration, WebView for YouTube content, and SQLite-based user data persistence.

## Main Features
- User login and registration system with local SQLite database
- Camera-based pose detection activity
- YouTube video embedding via WebView (with predefined video IDs)
- Multiple language/country support
- Welcome screen onboarding flow

## Technologies Used
- **Languages**: Kotlin (MainActivity, PoseDetectionActivity) + Java (Login, Registration, DBHandler, UserModal)
- **Android Gradle Plugin**: 8.2.1
- **Kotlin Version**: 1.9.22
- **Google Services**: Not configured (no google-services.json in repository)
- **Dependencies**: AndroidX libraries, WebView, SQLite, JSON processing
- **IDE**: Android Studio

## Architecture
Mixed Kotlin/Java architecture with activities for Welcome, Login, Registration, Main, Camera, and Pose Detection. Database handling via DBHandler (SQLiteOpenHelper) with UserModal for data structure. YouTube content loaded via WebView with embedded video IDs.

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

## Security Note
This project includes a local SQLite database for user authentication. Passwords are stored in the local database - this is the app's core functionality. For open source use, users should follow appropriate credential storage practices for their own deployments.

## Known Limitations
- Plaintext password storage in local database (core functionality, not a bug)
- Firebase services not configured (no google-services.json in repository)
- Camera permission required for pose detection feature

## License
See LICENSE file for license rights and limitations.