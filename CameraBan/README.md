# CameraBan

## Overview
CameraBan is a system-level Android application that blocks the device camera using the DeviceAdmin receiver mechanism and foreground service with overlay window. The app is designed to prevent unauthorized camera access.

## Purpose
This project demonstrates Android device administration features, including camera blocking via DevicePolicyManager, overlay windows for visual indication, and foreground service management.

## Main Features
- Camera blocking via DeviceAdmin receiver
- Floating overlay window when camera is blocked
- Device administrator permissions for camera control
- Service that can be toggled on/off
- App detection and blocking of camera usage

## Technologies Used
- **Language**: Java
- **Android Gradle Plugin**: 7.4.1
- **Dependencies**: AndroidX libraries, DevicePolicyManager, NotificationCompat
- **IDE**: Android Studio

## Architecture
Device administration-based architecture with DeviceOwnerReceiver for managing camera restrictions. MainActivity handles the UI with switch control for enabling/disabling camera blocking. CameraService runs as a foreground service with overlay window to display the blocked camera indication. The app uses DevicePolicyManager to enforce camera disabled state.

## Requirements
- Android SDK 22+ (minSdk inferred from manifest)
- Android SDK 31+ (targetSdk inferred from manifest)
- Device administrator permissions must be granted by user at runtime
- Android Studio with Gradle 7.4.1 compatibility

## Installation
1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device
4. First run will prompt for Device Administrator setup - must be granted in system settings
5. Enable camera blocking via the in-app switch

## Build and Run
```bash
./gradlew assembleDebug
# Or run via Android Studio
```

## Permissions Overview
The app requests the following permissions (reviewed for open-source compliance):

- `SYSTEM_ALERT_WINDOW` - for overlay window display (required to show camera blocked indication over other apps)
- `FOREGROUND_SERVICE` - for running foreground service (required to maintain camera blocking service)
- `PACKAGE_USAGE_STATS` - for usage statistics access (required for monitoring camera usage patterns; added with tools:ignore for protected permissions awareness)
- `INTERNET` - network access

## Permissions Removed
The following permissions were removed as not essential for camera blocking functionality:

- `GET_TASKS` - deprecated permission for reading running tasks; not essential for camera blocking and may trigger security reviews
- `KILL_BACKGROUND_PROCESSES` - permission for killing other apps' processes; not essential for camera blocking functionality

## Permissions Rationale
- `SYSTEM_ALERT_WINDOW` is required to display the overlay window that indicates the camera is blocked. Without this, users would not see visual feedback that camera blocking is active.
- `FOREGROUND_SERVICE` is required to keep the camera blocking service running in the foreground. Android requires foreground service type notifications for long-running services.
- `PACKAGE_USAGE_STATS` provides access to usage statistics for monitoring which apps are using the camera. This is useful for the app's core functionality of blocking camera access.
- `BIND_DEVICE_ADMIN` is required for the DeviceAdmin receiver mechanism that enables camera blocking at the system level. Users must grant device administrator permission at runtime for the app to enforce camera restrictions.

## Known Limitations
- Requires Device Administrator permission which may not be granted on all devices
- Some permissions (particularly GET_TASKS and KILL_BACKGROUND_PROCESSES which have been removed) are deprecated and may trigger security reviews on some platforms
- Overlay window may interfere with other apps if not properly configured
- Android 10+ may restrict some background functionality

## License
See LICENSE file for license rights and limitations.