# LesMillFire Development Guidelines

## Project Overview
LesMillFire is a lightweight native Android application for Amazon Fire TV devices that provides an optimized interface to the Les Mills On Demand service via an embedded WebView.

## Key Requirements
- Target: Amazon Fire TV Stick (Fire OS 7.7 / API 28 minimum)
- Technology: Native Kotlin with Android SDK and AndroidX
- Purpose: WebView wrapper for https://lesmillsondemand.com/en-gb/
- Scope: Minimal UI, session persistence, fullscreen video, Fire TV remote control

## Architecture
- **MainActivity**: WebView host with fullscreen handling
- **WebViewClient**: Manages page loading and error handling
- **SessionManager**: Persists cookies and login state
- **FullscreenHandler**: Manages immersive fullscreen video playback

## Build Configuration
- **minSdkVersion**: 28 (Fire OS 7.7 / Android 9)
- **targetSdkVersion**: 34 (latest stable)
- **Build System**: Gradle with Maven Central dependencies
- **Output**: Debug and Release APKs optimized for Fire TV

## Development Guidelines
- Use Kotlin exclusively for new code
- Maintain minimal dependencies (AndroidX only)
- Test on Fire TV emulator or physical device
- Prioritize stability and performance
- Document non-obvious implementation details

## File Structure
```
lesmillsfire/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/lesmillsfire/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── WebViewClient.kt
│   │   │   │   └── SessionManager.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── mipmap-*/ (launcher icons)
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## Common Tasks
- **Build Debug APK**: `./gradlew assembleDebug`
- **Build Release APK**: `./gradlew assembleRelease`
- **Run Tests**: `./gradlew test`
- **Clean Build**: `./gradlew clean build`

## Troubleshooting
- Ensure Android SDK Platform 28+ is installed
- Build Tools version 34.0.0+
- Java 11 or higher
- For Fire TV testing, use Android Emulator with Fire TV skin or physical device

## Code Style
- Follow Kotlin conventions
- Use meaningful variable names
- Document complex logic
- Keep functions focused and small
