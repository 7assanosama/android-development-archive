# EasyMoji

## Overview
EasyMoji is an emoji keyboard and symbol application featuring a floating window and various input methods for emoji and symbol selection. The app includes multiple activity types for different emoji categories and input methods.

## Purpose
This project demonstrates floating window implementation, multiple activity patterns, and resource management for emoji and symbol display in an Android application.

## Main Features
- Multiple emoji categories (Japanese, Arabic, symbols, text forms, stickers)
- Floating window with overlay capabilities
- Various emoji categories: Japanese emoji, Zaghrafa, text forms, symbols, stickers
- Main activity with tabbed interface for different emoji types
- Service for floating window management

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 7.4.1
- **Dependencies**: AndroidX libraries, Material Components, NotificationCompat
- **IDE**: Android Studio

## Architecture
The app uses a MainActivity as the central hub with multiple tabbed activities for different emoji categories. A FloatingService manages the overlay window capability. Activities include: JapaneseEmojiToPNG, Zaghrafa, Settings, JapaneseEmoji, TextForms, TextSymbols, Stickers, and MainActivity.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android Studio with Gradle 7.4.1 compatibility
- Large heap recommended (android:largeHeap="true" in manifest)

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
- Large heap mode enabled (android:largeHeap="true") - may not be needed for all use cases
- Floating window uses SYSTEM_ALERT_WINDOW permission
- Emoji categories are fixed and not dynamically extensible

## License
See LICENSE file for license rights and limitations.