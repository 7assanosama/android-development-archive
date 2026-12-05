# Doyoyknow

## Overview
Doyoyknow is a trivia/quiz game application featuring multiple categories, language support, and a question-answer format with visual content. The app presents users with questions and multiple-choice options.

## Purpose
This project serves as an educational/trivia game demonstrating recycler view usage, JSON data parsing, staggered grid layout, and material design components with multilingual support.

## Main Features
- Multiple categories with image-based questions
- Language selection and support (multiple languages)
- Staggered grid layout for question presentation
- Score tracking and result display
- "Ask Me" game mode with timer
- Favorite activity for saving preferred items
- Raw resource data for question content

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 7.4.1
- **Dependencies**: AndroidX recyclerview, CardMaterial, JSON parsing, StaggeredGridLayoutManager
- **IDE**: Android Studio

## Architecture
The app uses a MainActivity that loads data from raw resource JSON files via PrefMange (Preferences management). ContentAdapter displays items in a StaggeredGridLayoutManager. The app has multiple activities: Main, Language, AskMe, Favorite, and ReadMore. Data is stored as raw resource files with JSON structure containing questions, options, images, and descriptions.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android Studio with Gradle 7.4.1 compatibility
- Raw resource files (included in project)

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
- Question data is hardcoded in raw resource files - not easily extensible
- Ad initialization scaffolding present but not actively serving ads
- Some older dependency versions used

## License
See LICENSE file for license rights and limitations.