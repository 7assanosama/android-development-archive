# Quran

## Overview
Quran is a Quran-related application with prayer times and Islamic features. The project provides Quranic content, prayer schedules, and related Islamic information to users.

## Purpose
This project provides Islamic content including Quran verses, prayer times, and related features for Muslim users. It demonstrates Firebase integration, Kotlin/Java mixed usage, and resource management for religious content.

## Main Features
- Quran verses and content display
- Prayer times calculation/notification
- Islamic features and information
- Firebase-backed features (likely cloud data, user preferences)

## Technologies Used
- **Languages**: Kotlin + Java
- **Android Gradle Plugin**: 7.4.1
- **Kotlin Version**: 1.8.20-RC
- **Google Services**: Not configured (no google-services.json in repository; plugin not applied in build.gradle)
- **Dependencies**: Firebase dependencies, AndroidX libraries, JSON processing, Time calculation
- **IDE**: Android Studio

## Additional Dependencies
- Uses jitpack.io repository for some dependencies
- Raw resource files for Islamic content

## Architecture
Mixed Kotlin/Java application with activities and fragments for Quran content display, prayer time calculations, and Islamic features. Firebase integration for backend services or user data. The app likely includes raw resource Qur'an text and prayer schedule calculations.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android SDK 31+ (targetSdk, from build config 7.4.1 with target 31)
- Android Studio with Gradle 7.4.1 compatibility
- Kotlin 1.8.20-RC plugin
- Note: google-services.json not present; plugin not applied; Firebase services will not function without configuration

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
- This project uses jitpack.io as a repository for some dependencies
- Religious content may require additional licensing review for open source publication
- Note: google-services.json not present; plugin not applied; Firebase services will not function without configuration

## Known Limitations
- Religious content - may require licensing review for open source publication
- Firebase not configured (no google-services.json; plugin not applied in build.gradle)
- Kotlin 1.8.20-RC is a release candidate version
- jitpack.io dependency - verify transitive licenses
- Content is hardcoded in raw resource files

## License
See LICENSE file for license rights and limitations.