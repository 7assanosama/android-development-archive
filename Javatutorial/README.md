# Javatutorial

## Overview
Javatutorial is a Java-focused Android tutorial project demonstrating fundamental Android concepts and basic application structure. This project serves as an educational resource for learning Android development with Java.

## Purpose
This project showcases fundamental Android concepts including activity lifecycle, UI components, layouts, and basic Android programming patterns using Java.

## Main Features
- Basic Android application structure
- Activity lifecycle demonstrations
- Standard UI components (TextView, Button, etc.)
- Layout resource design
- Toast messages and user feedback
- Menu and options handling

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 7.4.1
- **Dependencies**: androidx.appcompat:appcompat, com.google.android.material:material, androidx.constraintlayout:constraintlayout, junit:junit, androidx.test.ext:junit, androidx.test.espresso:espresso-core
- **IDE**: Android Studio

## Architecture
Standard Android activity-based architecture with a main activity and supporting activities for different tutorial concepts. The project uses traditional XML layouts with Java-based activity logic.

## Requirements
- Android SDK 22+ (minSdk inferred from build configuration)
- Android SDK 33 (targetSdk)
- Android Studio with Gradle 7.4.1 compatibility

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
- Uses older Android Gradle Plugin 7.4.1
- Designed for educational purposes, not production use
- Basic UI without advanced material design components

## License
See LICENSE file for license rights and limitations.