# Android Development Archive

A curated archive of standalone Android projects built with Java and/or Kotlin. This repository preserves learning projects, utility apps, and experimental prototypes in one place for reference, study, and reuse.

> This is a multi-project archive, not a single Gradle project. Open each project folder individually in Android Studio.

## Repository at a Glance

- **Projects:** 4 independent Android apps
- **Languages:** Java and Kotlin (mixed across projects)
- **Build systems:** Gradle (project-specific configurations)
- **Structure:** One top-level folder per project, each with its own app module, resources, and Gradle configuration

## Projects

| # | Project | Description | Main Technologies | Directory |
|---|---------|-------------|-------------------|-----------|
| 1 | Batterylivewallpaper | Live wallpaper app that reflects device battery state, with customization options for wallpaper appearance. | Java, Android Live Wallpaper API, Android Services/Receivers | [`Batterylivewallpaper/`](./Batterylivewallpaper/) |
| 2 | EasyMoji | Emoji and text-symbol utility with categorized content, text styling/decoration tools, and a floating window for quick access. | Java, Android Overlay/Foreground Service, AndroidX | [`EasyMoji/`](./EasyMoji/) |
| 3 | my_dark_wallpapers | Wallpaper collection app for browsing and applying dark-themed wallpapers, with favorites and local image handling. | Java, AndroidX, Networking/Image loading | [`my_dark_wallpapers/`](./my_dark_wallpapers/) |
| 4 | theplatform | Educational/course-platform application featuring courses, lessons, exams, and teacher screens. | Kotlin + Java, AndroidX, Material Components, ViewBinding | [`theplatform/`](./theplatform/) |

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
2. In Android Studio, choose **Open** (not "Import") and select a specific project folder (for example, `theplatform/`).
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
+-- Batterylivewallpaper/
+-- EasyMoji/
+-- my_dark_wallpapers/
+-- theplatform/
+-- .gitignore
+-- README.md
```

Each project directory contains its own Android app module, Gradle files, and project-specific resources.

## Maintenance / Cleanup Policy

To keep the archive clean and safe to publish:
- Source code, resources, manifests, Gradle configs, and project documentation are preserved.
- Generated/local artifacts (such as `build/`, `.gradle/`, `.idea/`, local properties, and compiled release outputs) are excluded from version control.
- Android source-set directories under `src/debug/` and `src/release/` are preserved as source code (not treated as generated output folders).
- No secrets, keystores, or machine-specific signing credentials are committed.

## Contributing

This repository is primarily an archive. If you spot documentation issues or a safe cleanup improvement, feel free to open an issue or pull request.

## License

License terms may vary by project. Check each project folder for its own `LICENSE` or licensing notes before reuse.