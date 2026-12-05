# AutoClicks

## Overview
AutoClicks is an Android automation tool that displays a floating window for click automation and screen position tracking. The app allows users to automate screen touches and track positions for various purposes.

## Purpose
This project serves as a screen automation and position tracking tool, demonstrating floating services, overlay windows, and touch event handling on Android.

## Main Features
- Floating window that can be moved and positioned anywhere on the screen
- Touch event automation with click coordination
- Position tracking and coordinate recording
- Multiple activity support (Splash, Main, Terminal, Pos, Splash)
- Notification foreground service support

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 8.0.2
- **Dependencies**: androidx.appcompat:appcompat:1.6.1, com.google.android.material:material:1.5.0, androidx.constraintlayout:constraintlayout:2.1.4
- **IDE**: Android Studio

## Architecture
Activity-based architecture with a foreground service (FloatingService) that manages the overlay window. The app uses multiple activities for different modes of operation: Splash (launcher), Main, Terminal (text input/coordinate entry), Pos (position tracking), and Splash (onboarding).

## Requirements
- Android SDK 22+ (minSdk)
- Android SDK 33 (targetSdk)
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
- Designed for educational/automation purposes
- Permissions required (SYSTEM_ALERT_WINDOW, FOREGROUND_SERVICE) may limit compatibility on newer Android versions
- Not available on Google Play Store

## License
See LICENSE file for license rights and limitations.