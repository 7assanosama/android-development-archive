# android-development-archive

Repository of legacy Android Studio projects built with Java and Kotlin.

## Repository Overview

This collection represents Android development experiments and practical work spanning several years of learning and development. The projects were built using Android Studio with both Java and Kotlin, targeting various Android API levels and showcasing different aspects of Android development.

These projects represent my practical work and experiments in Android development, ranging from simple tutorials to more complex applications involving services, receivers, and custom views.

## Project Catalog

| Project | Description | Technologies |
|---|---|---|
| AutoClicks | Automation tool that displays a floating window for click automation and screen position tracking | Java, Android Gradle Plugin 8.0.2, Material Components |
| Batterylivewallpaper | Live wallpaper project demonstrating battery-aware animation and custom visual effects | Java, Android Gradle Plugin 8.0.2 |
| Bodyposedetectionapp | Activity and pose detection application using camera input with user authentication system | Kotlin + Java, Android Gradle Plugin 8.2.1, Firebase |
| CameraBan | System-level app that blocks the camera using DeviceAdmin receiver and overlay service | Java, Android Gradle Plugin 7.4.1 |
| Doyoyknow | Trivia/quiz game with multiple categories and language support | Java, Android Gradle Plugin 7.4.1 |
| EasyMoji | Emoji keyboard and symbol app with floating window and various input methods | Java, Android Gradle Plugin 7.4.1 |
| hodan_lil_motaqueen | Basic Android application with core activities and database handling | Kotlin + Java, Android Gradle Plugin 8.2.1 |
| Javatutorial | Java-focused Android tutorial project demonstrating fundamental concepts | Java, Android Gradle Plugin 7.4.1 |
| my_dark_wallpapers | Collection of dark-themed wallpapers with settings and preview | Java, Android Gradle Plugin 7.4.1 |
| MyDarkWall | Dark wallpaper application with material design interface | Kotlin, Android Gradle Plugin 8.2.2 |
| Passgeneratorandsaver | Password generation and storage utility with secure storage | Kotlin + Java, Android Gradle Plugin 8.2.2 |
| Passwordgeneratorandsaver | Alternative password generator and saver with material design | Java, Android Gradle Plugin 8.2.2 |
| Quran | Quran-related application with prayer times and Islamic features | Kotlin + Java, Android Gradle Plugin 7.4.1, Firebase |
| tafser | Content display application with multiple language support and raw resource data | Kotlin + Java, Android Gradle Plugin 7.4.1, Firebase |
| Textfromweb | Android app fetching and displaying text from web sources | Java, Android Gradle Plugin 8.0.2 |
| texts | Simple text-based application with material design interface | Java, Android Gradle Plugin 8.0.2 |
| theplatform | Application demonstrating platform-integrated features and services | Kotlin, Android Gradle Plugin with Google Services |
| WhatsApptools | Utility tools related to WhatsApp integration and features | Kotlin + Java, Android Gradle Plugin 8.0.2 |

## Technologies Used Across the Collection

- **Android Gradle Plugin**: Versions 7.4.1 through 8.2.2
- **Programming Languages**: Java, Kotlin (mixed usage across projects)
- **Build Systems**: Gradle with both Groovy DSL and Kotlin DSL (build.gradle.kts)
- **UI Components**: Material Design, ConstraintLayout, traditional XML layouts
- **Architecture**: Activity-based approach with some Kotlin-specific patterns
- **Database**: SQLite (in Bodyposedetectionapp and Passgeneratorandsaver projects)
- **Network**: Web requests, JSON parsing, Firebase integration (in select projects)
- **Permissions**: Varies by project from basic Internet to device administration and overlay windows

## Historical Context

These projects represent my journey in Android development, starting from fundamental Java-based Android tutorials to more advanced Kotlin implementations. The collection includes:

- **Early experiments** (2020-2021): Projects built with older Android Gradle Plugin versions (7.4.1) and Java
- **Transition phase** (2021-2022): Migration to Kotlin and newer AGP versions (8.0.x, 8.2.x)
- **Practical applications**: Apps solving real problems (camera blocking, password generation, automation)
- **Learning projects**: Tutorials, examples, and demonstrations of specific Android concepts

The repository preserves the evolution of Android development practices, including:
- Build system evolution from Groovy to Kotlin DSL
- Permission model changes across Android versions
- Firebase integration patterns
- Jetpack and AndroidX adoption
- Material Design evolution

## Individual Project Links

Each project has its own README.md with detailed information:
- AutoClicks
- Batterylivewallpaper
- Bodyposedetectionapp
- CameraBan
- Doyoyknow
- EasyMoji
- hodan_lil_motaqueen
- Javatutorial
- my_dark_wallpapers
- MyDarkWall
- Passgeneratorandsaver
- Passwordgeneratorandsaver
- Quran
- tafser
- Textfromweb
- texts
- theplatform
- WhatsApptools

## Prerequisites

To build and run these projects:

1. **Android Studio** (latest recommended version, some projects may work with older versions matching their AGP version)
2. **Android SDK** with platform versions matching each project's `minSdk` and `targetSdk` settings
3. **Gradle** (included via wrapper `gradlew` in each project)
4. **Firebase configuration** (`google-services.json`) for projects using Firebase services (see individual project READMEs)

## Installation and Setup

1. Clone this repository
2. Open any project in Android Studio
3. Allow Gradle to sync and download dependencies
4. Ensure `local.properties` points to your Android SDK (generated automatically on first build)
5. For Firebase projects, place `google-services.json` in the appropriate module
6. Build and run on a device or emulator

## Build and Run

Each project can be built using Android Studio or from the command line:

```bash
# From project root
./gradlew assembleDebug

# Or open in Android Studio and click "Run"
```

Configuration instructions vary by project - see individual README.md files for:
- Minimum SDK version requirements
- Target SDK version
- Required dependencies
- ProGuard/R8 configuration
- signing configurations (none of these projects have release keystores committed)

## License

Each project should have its own LICENSE file. See individual project README.md files for license information. If no license is specified, these projects are for educational purposes and can be used as learning references.

---

**Note:** These projects represent legacy Android development work using Java and Kotlin. They demonstrate the evolution of Android development practices and may require updates to build with current toolchains. Please review each project individually for suitability and compliance with your intended use."# android-development-archive" 
