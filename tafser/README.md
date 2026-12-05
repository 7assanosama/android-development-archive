# tafser

## Overview
tafser is a content display application with multiple language support and raw resource data. The project provides multimedia content across various languages and categories.

## Purpose
This project serves as a content display platform showing images and text across multiple languages, demonstrating raw resource management, JSON parsing, and multi-language support in Android.

## Main Features
- Multiple language support (Arabic, English, and many more)
- Image-based content display with URLs
- JSON data parsing from raw resources
- Content categorized by language/region
- Staggered grid layout for content presentation
- Share and rate functionality

## Technologies Used
- **Languages**: Kotlin + Java
- **Android Gradle Plugin**: 7.4.1
- **Kotlin Version**: 1.8.20-RC
- **Google Services**: Not configured (plugin not applied in build.gradle; no google-services.json in repository)
- **Repositories**: google(), mavenCentral(), jitpack.io
- **Dependencies**: AndroidX recycler, CardMaterial, JSON processing, Glide/Image loading

## Repositories Used
- Google Maven Central
- jitpack.io (for additional dependencies)

## Architecture
The app uses MainActivity to load data from raw resource JSON files. The JSON structure contains items with id, image resource, title, short description, full description, date, and URL. ContentAdapter displays items in a StaggeredGridLayoutManager. Language selection changes the raw resource file loaded. Data is shuffled after loading.

## Requirements
- Android SDK (minSdk inferred from project settings)
- Android SDK 31+ (targetSdk, from build config 7.4.1 with target 31)
- Android Studio with Gradle 7.4.1 compatibility
- Kotlin 1.8.20-RC plugin

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device/emulator

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Notes
- Project uses jitpack.io in addition to Google Maven Central
- Raw resource JSON files contain the content data
- Multiple language support through resource file switching

## Known Limitations
- jitpack.io dependency - verify transitive licenses
- Kotlin 1.8.20-RC is a release candidate version
- Content is hardcoded in raw resource files

## License
See LICENSE file for license rights and limitations.