# WhatsApptools

## Overview
WhatsApptools is a utility application related to WhatsApp integration and features. The project provides tools and features related to WhatsApp communication and functionality.

## Purpose
This project serves as a utility tool demonstration for WhatsApp-related features, providing integration and utility functions for WhatsApp users.

## Main Features
- WhatsApp-related utility tools
- Communication features
- Integration with WhatsApp platform
- Material design user interface

## Technologies Used
- **Languages**: Kotlin + Java
- **Android Gradle Plugin**: 8.0.2
- **Kotlin Version**: 1.8.20
- **Dependencies**: AndroidX libraries, Material Components, core Java libraries
- **IDE**: Android Studio

## Architecture
The app uses a MainActivity as the central hub with multiple features accessible via navigation drawer or action bar. Activities include Main, AskMe (quiz/game mode), Favorite, Language selection, and Splash screen. The app implements standard Android navigation patterns with drawer layout and menu options.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android SDK 33 (targetSdk, from build config 8.0.2 with Kotlin 1.8.20)
- Android Studio with Gradle 8.0.2 compatibility
- Kotlin 1.8.20 plugin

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
- Kotlin 1.8.20 version (mid-range Kotlin version)
- WhatsApp-specific features may depend on platform version
- Utility-focused, not a core WhatsApp client

## License
See LICENSE file for license rights and limitations.