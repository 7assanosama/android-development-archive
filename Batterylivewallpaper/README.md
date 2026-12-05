# Batterylivewallpaper

## Overview
Batterylivewallpaper is a live wallpaper project demonstrating battery-aware animation and custom visual effects that respond to device battery state.

## Purpose
This project showcases how to create a live wallpaper that adapts its behavior and appearance based on the device's battery level and charging state, providing an engaging visual experience while being mindful of power consumption.

## Main Features
- Live wallpaper that responds to battery level changes
- Custom visual effects and animations
- Battery state awareness (charging/discharging)
- Settings interface for user customization

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 8.0.2
- **Dependencies**: Standard AndroidX libraries for wallpaper services
- **IDE**: Android Studio

## Architecture
Wallpaper Service-based architecture with a Service that extends WallpaperService. The wallpaper responds to broadcast events for battery state changes and updates the visual rendering accordingly.

## Requirements
- Android SDK 22+ (minSdk)
- Android SDK 33 (targetSdk)
- Android Studio with Gradle 8.0.2 compatibility

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Set as live wallpaper via Home > Wallpaper > Live wallpapers
4. Build and run to see the wallpaper in action

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Known Limitations
- Wallpaper behavior limited to battery state changes
- May impact battery life depending on animation complexity
- Requires live wallpaper selection to take effect

## License
See LICENSE file for license rights and limitations.