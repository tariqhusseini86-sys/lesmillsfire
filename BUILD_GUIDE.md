# LesMillFire Build Guide

## Quick Start

### Prerequisites
- Android Studio (latest)
- Android SDK 28+ installed
- Java 11+ configured

### Building the Debug APK
```bash
cd lesmillsfire
./gradlew assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

### Building the Release APK
```bash
cd lesmillsfire
./gradlew assembleRelease
```
Output: `app/build/outputs/apk/release/app-release.apk`

### Installing on Fire TV

**Via ADB:**
```bash
adb connect <FIRE_TV_IP>:5555
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Project Structure

```
lesmillsfire/
├── .github/
│   └── copilot-instructions.md
├── .gradle/                          (generated)
├── app/
│   ├── build/                        (generated - APK output)
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/lesmillsfire/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── LesMillsWebViewClient.kt
│   │   │   │   └── LesMillsWebChromeClient.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── dimens.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── mipmap-*/           (icons)
│   │   │   └── AndroidManifest.xml
│   │   ├── test/                     (unit tests)
│   │   └── androidTest/              (instrumentation tests)
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── .gitignore
├── README.md
└── BUILD_GUIDE.md
```

## Next Steps

1. **Open in Android Studio**
   - File → Open → Select lesmillsfire folder
   - Wait for Gradle sync

2. **Resolve Dependencies**
   - Android Studio will prompt for missing SDK components
   - Accept all prompts to install

3. **Build Project**
   - Build → Make Project
   - Or run: `./gradlew build`

4. **Test Locally**
   - Run on Fire TV emulator or physical device

## Common Build Commands

```bash
# Full build (both debug and release)
./gradlew build

# Build debug only
./gradlew assembleDebug

# Build release only
./gradlew assembleRelease

# Clean build (removes all generated files)
./gradlew clean build

# Run tests
./gradlew test

# Check for lint issues
./gradlew lint

# Display help
./gradlew help
```

## Gradle Wrapper

The project uses Gradle Wrapper (`gradlew` and `gradlew.bat`), which:
- Downloads and runs the correct Gradle version automatically
- Ensures consistency across all environments
- No need to install Gradle separately

## Troubleshooting

### "Could not find com.android.application"
- Ensure Android SDK is installed
- Check SDK path in local.properties or Android Studio settings

### Build fails with "compileSdk 34"
- Install Android SDK Platform 34
- Android Studio → Tools → SDK Manager → SDK Platforms → Android 14

### "Gradle sync failed"
- File → Sync Now
- Or: `./gradlew sync`

### WebView issues
- Verify androidx.webkit:webkit:1.8.0 is in dependencies
- On Fire TV, system WebView may be different than typical Android

### APK won't install
- Check storage on Fire TV device
- Verify device API level is 28+
- Try: `adb uninstall com.lesmillsfire` then reinstall

## Performance Tips

- First build takes longer (downloading dependencies)
- Subsequent builds are faster due to caching
- Use `--parallel` flag for faster builds: `./gradlew build --parallel`
- Enable Gradle daemon for faster rebuilds

## Version Information

- **Kotlin**: 1.9.22
- **Android Gradle Plugin**: 8.2.0
- **minSdkVersion**: 28 (Fire OS 7.7)
- **targetSdkVersion**: 34 (Android 14)
- **Java**: 11+

## Documentation

See README.md for complete project documentation.
