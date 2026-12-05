# texts

## Overview
texts is a simple text-based Android application with a material design interface. The project provides a clean, simple interface for text display and interaction.

## Purpose
This project provides a minimal text-focused Android application demonstrating material design principles and basic Android application structure.

## Main Features
- Material design user interface
- Text display and interaction
- Simple and clean UI focus

## Technologies Used
- **Language**: Mixed (based on build.gradle with no google-services plugin)
- **Android Gradle Plugin**: 8.0.2
- **Google Services**: Not configured (README inaccuracy confirmed - plugin claimed but not applied at app level)
- **IDE**: Android Studio

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android SDK 33 (targetSdk, from build config 8.0.2)
- Android Studio with Gradle 8.0.2 compatibility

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
- Firebase required for full functionality (but google-services.json not present and plugin not applied)
- Limited functionality beyond basic text display
- Google Services plugin without configured google-services.json will cause build errors (as claimed in original README, but plugin was never actually applied)

## License
See LICENSE file for license rights and limitations.