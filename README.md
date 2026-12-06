# Android Development Archive

A curated archive of **18 standalone Android projects** built with Java and/or Kotlin. This repository preserves a collection of learning projects, utility apps, and experimental prototypes in one place for reference, study, and reuse.

> This is a multi-project archive, not a single Gradle project. Open each project folder individually in Android Studio.

## Repository at a Glance

- **Projects:** 18 independent Android apps
- **Languages:** Java, Kotlin, and mixed Kotlin/Java
- **Build systems:** Gradle (Groovy & Kotlin DSL, depending on project)
- **Structure:** One top-level folder per project, each with its own source, resources, and Gradle configuration

## Projects

| # | Project | Description | Main Technologies | Directory |
|---|---------|-------------|-------------------|-----------|
| 1 | AutoClicks | Floating-window automation tool for screen tap/position assistance and coordinate tracking. | Java, Android SDK, Overlay/Foreground Service | [`AutoClicks/`](./AutoClicks/) |
| 2 | Batterylivewallpaper | Live wallpaper that adapts its visuals based on device battery state. | Java, Android Live Wallpaper API | [`Batterylivewallpaper/`](./Batterylivewallpaper/) |
| 3 | Bodyposedetectionapp | Camera-based pose detection demo with local user login/registration and embedded video content. | Kotlin + Java, Camera, SQLite, WebView | [`Bodyposedetectionapp/`](./Bodyposedetectionapp/) |
| 4 | CameraBan | Device-admin utility that blocks camera access and shows an overlay/foreground service indicator. | Java, DevicePolicyManager, Overlay Service | [`CameraBan/`](./CameraBan/) |
| 5 | Doyoyknow | Trivia/quiz game with categories, multilingual content, and image-based questions. | Java, RecyclerView, JSON assets, Material Components | [`Doyoyknow/`](./Doyoyknow/) |
| 6 | EasyMoji | Emoji/symbol utility with categorized content and floating-window input support. | Java, Overlay Window, AndroidX | [`EasyMoji/`](./EasyMoji/) |
| 7 | hodan_lil_motaqueen | Foundational multi-screen Android app with local SQLite-backed user flows. | Kotlin + Java, SQLite, AndroidX | [`hodan_lil_motaqueen/`](./hodan_lil_motaqueen/) |
| 8 | Javatutorial | Beginner-oriented Java/Android tutorial app demonstrating core Android concepts. | Java, Android SDK, AndroidX | [`Javatutorial/`](./Javatutorial/) |
| 9 | MyDarkWall | Dark-themed wallpaper app with a clean Material-style interface. | Java, Material Components, AndroidX | [`MyDarkWall/`](./MyDarkWall/) |
| 10 | my_dark_wallpapers | Dark wallpaper collection app with preview/settings-style selection flow. | Java, AndroidX | [`my_dark_wallpapers/`](./my_dark_wallpapers/) |
| 11 | Passgeneratorandsaver | Password generator and local password-saving utility. | Kotlin, AndroidX, Material Components | [`Passgeneratorandsaver/`](./Passgeneratorandsaver/) |
| 12 | Passwordgeneratorandsaver | Alternative password generator/saver app with a Material interface. | Kotlin, AndroidX, Material Components | [`Passwordgeneratorandsaver/`](./Passwordgeneratorandsaver/) |
| 13 | Quran | Quran reading/prayer-times oriented Islamic app. | Kotlin, AndroidX, ViewBinding, Material Components | [`Quran/`](./Quran/) |
| 14 | tafser | Multimedia/content display app with multilingual raw-resource content. | Kotlin, AndroidX, ViewBinding, JSON/raw resources | [`tafser/`](./tafser/) |
| 15 | Textfromweb | Simple app that fetches and displays text content from the web. | Java, Networking/JSON parsing, AndroidX | [`Textfromweb/`](./Textfromweb/) |
| 16 | Texts | Minimal text-focused Android app with a simple Material UI. | Java, AndroidX, Material Components | [`Texts/`](./Texts/) |
| 17 | theplatform | Platform-integration demo app with modern Android/Kotlin setup. | Kotlin + Java, Gradle Kotlin DSL, AndroidX, Material Components | [`theplatform/`](./theplatform/) |
| 18 | WhatsApptools | Utility app with WhatsApp-related helper features. | Kotlin, AndroidX, Material Components | [`WhatsApptools/`](./WhatsApptools/) |

## How to Use

### Prerequisites
- **Android Studio** (latest stable recommended)
- **Android SDK** matching each project's configured SDK levels
- **JDK** compatible with the project's Gradle/AGP version (varies by project)

### Open a Project
1. Clone the repository:
   ```bash
   git clone https://github.com/7assanosama/android-development-archive.git
   ```
2. In Android Studio, choose **Open** (not "Import") and select a specific project folder (for example, `Quran/`).
3. Let Gradle sync finish.
4. Build or run on an emulator/device.

### Notes
- Projects are independent; dependencies and Gradle versions may differ between them.
- Some projects are older and may require matching older AGP/Gradle/JDK versions.
- Firebase/Google services configuration files (such as `google-services.json`) are not included; related features may be disabled or require your own configuration.
- Release signing keys/certificates are not included.

## Repository Structure

```text
android-development-archive/
├── AutoClicks/
├── Batterylivewallpaper/
├── Bodyposedetectionapp/
├── CameraBan/
├── Doyoyknow/
├── EasyMoji/
├── hodan_lil_motaqueen/
├── Javatutorial/
├── MyDarkWall/
├── my_dark_wallpapers/
├── Passgeneratorandsaver/
├── Passwordgeneratorandsaver/
├── Quran/
├── tafser/
├── Textfromweb/
├── Texts/
├── theplatform/
├── WhatsApptools/
├── .gitignore
└── README.md
```

Each project directory contains its own Android app module(s), Gradle files, and project-specific README where available.

## Maintenance / Cleanup Policy

To keep the archive clean and safe to publish:
- Source code, resources, manifests, Gradle configs, and project documentation are preserved.
- Generated/local artifacts (such as `build/`, `.gradle/`, `.idea/`, local properties, and compiled release outputs) are excluded from version control.
- No secrets, keystores, or machine-specific signing credentials are committed.

## Contributing

This repository is primarily an archive. If you spot documentation issues or a safe cleanup improvement, feel free to open an issue or pull request.

## License

License terms may vary by project. Check each project folder for its own `LICENSE` or licensing notes before reuse.
