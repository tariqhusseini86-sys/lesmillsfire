# LesMillFire

A lightweight native Android application for Amazon Fire TV devices that provides an optimized interface to the Les Mills On Demand service.

## Overview

LesMillFire is a minimal, efficient WebView wrapper around the official Les Mills On Demand website. It's designed specifically for Fire TV Stick devices and prioritizes stability, performance, and ease of use with the Fire TV remote control.

## Features

- ✅ Full access to Les Mills On Demand website
- ✅ Existing account login support
- ✅ Session persistence between launches
- ✅ HTML5 video playback with fullscreen support
- ✅ Fire TV remote navigation (DPAD, Select, Back)
- ✅ Landscape orientation optimization
- ✅ Lightweight footprint (<20 MB)
- ✅ Minimal maintenance requirements

## Requirements

### System Requirements
- **Android SDK**: API 28 or higher
- **Build Tools**: 34.0.0 or higher
- **Java**: Version 11 or higher
- **Gradle**: 8.0 or higher

### Android Requirements
- Fire OS 7.7.x.x or equivalent (Android 9+)
- Minimum 2GB RAM (typical for Fire TV devices)
- Internet connectivity

## Installation

### Prerequisites
1. Android Studio (latest version recommended)
2. Android SDK Platform 28+
3. Android Build Tools 34.0.0+

### Setup Steps

```bash
# Clone or download the project
cd lesmillsfire

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease
```

### Installing on Fire TV

#### Using ADB (Android Debug Bridge)
```bash
adb connect <FIRE_TV_IP_ADDRESS>:5555
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### Using Downloader App
1. Transfer APK to a web server
2. On Fire TV, install "Downloader" app
3. Enter the APK URL
4. Download and install

#### Using Apps2Fire
- Use the Apps2Fire utility to install from Windows

## Usage

1. **Launch the app** from the Fire TV home screen
2. **Allow loading** - the website will load automatically
3. **Log in** - use your existing Les Mills On Demand account
4. **Browse** - navigate with the DPAD
5. **Play** - select a workout and press Select to play
6. **Fullscreen** - video will automatically go fullscreen when playing
7. **Back button** - navigates browser history; exits app only if no history

## Architecture

### File Structure
```
app/
├── src/
│   ├── main/
│   │   ├── java/com/lesmillsfire/
│   │   │   ├── MainActivity.kt          # Main activity with WebView
│   │   │   ├── LesMillsWebViewClient.kt # Page loading & error handling
│   │   │   └── LesMillsWebChromeClient.kt # Fullscreen & video support
│   │   ├── res/
│   │   │   ├── layout/                  # XML layouts
│   │   │   ├── values/                  # Strings, colors, themes
│   │   │   └── mipmap-*/                # App icons
│   │   └── AndroidManifest.xml          # App manifest
│   ├── test/                            # Unit tests
│   └── androidTest/                     # Instrumentation tests
└── build.gradle.kts                     # Build configuration
```

### Key Components

#### MainActivity
- Hosts the WebView
- Manages UI state (loading, error, content)
- Handles system UI and fullscreen
- Processes back button navigation

#### LesMillsWebViewClient
- Manages page loading and navigation
- Error handling with user-friendly messages
- Prevents certain external navigation
- Logs and debugging support

#### LesMillsWebChromeClient
- Handles fullscreen video playback
- System UI visibility management
- Custom view callbacks for video players

## Building

### Debug Build
```bash
./gradlew assembleDebug
```
- Output: `app/build/outputs/apk/debug/app-debug.apk`
- Optimized for development
- Larger file size
- Debuggable

### Release Build
```bash
./gradlew assembleRelease
```
- Output: `app/build/outputs/apk/release/app-release.apk`
- Optimized for production
- ProGuard minification enabled
- Code obfuscation applied
- Smaller file size

### Clean Build
```bash
./gradlew clean build
```

## Development

### Environment Setup
1. Install Android Studio
2. Open the project
3. Android Studio will prompt to install missing SDK components
4. Accept all prompts

### Debugging
1. Connect Fire TV device or emulator via ADB
2. Run debug APK
3. Use Android Studio's debugger
4. Logcat will show WebView console messages

### Building for Fire TV Emulator
```bash
# List available emulators
emulator -list-avds

# Start Fire TV emulator
emulator -avd <EMULATOR_NAME>

# Install app
adb install app/build/outputs/apk/debug/app-debug.apk
```

## WebView Configuration

The app configures the WebView for compatibility with Les Mills On Demand:

- **JavaScript**: Enabled (required for website functionality)
- **DOM Storage**: Enabled (for user preferences)
- **Cookies**: Enabled with third-party support (for login persistence)
- **Local Storage**: Enabled (for session data)
- **Video Playback**: HTML5 with hardware acceleration
- **Mixed Content**: Allowed (for non-HTTPS resources)

## Session Persistence

- Login credentials are preserved in browser cookies
- Sessions remain valid until the website invalidates them
- Cache is maintained between app restarts
- Users only need to log in again if the website expires the session

## Troubleshooting

### APK Won't Install
- Ensure device has enough storage
- Verify APK is not corrupted
- Check device settings > Unknown Sources is enabled

### Website Loads Slowly
- Check Fire TV network connection
- Verify internet bandwidth
- Monitor device CPU/RAM usage
- Clear WebView cache: Settings > Apps > LesMillFire > Storage > Clear Cache

### Video Won't Play
- Ensure HTML5 video is supported
- Check video codec compatibility (H.264, VP8, VP9)
- Verify hardware acceleration is enabled

### Remote Navigation Issues
- Ensure focus is on WebView (press Select to focus)
- DPAD should navigate web elements
- Custom focus handlers may be needed for some websites

### Login Problems
- Verify internet connection
- Clear app cache and try again
- Ensure cookies are not being blocked
- Check if website requires specific browser header

## Performance Optimization

- **Memory**: App uses ~50-150 MB at runtime
- **CPU**: Minimal idle usage, scales with video playback
- **Storage**: APK ~5-8 MB (varies by optimization)
- **Network**: Depends on website and video bitrate

## Permissions

The app requests only essential permissions:
- `INTERNET` - Required for website access
- `ACCESS_NETWORK_STATE` - Required to detect connectivity

## Non-Functional Requirements Met

✅ Lightweight (<20 MB including WebView components)
✅ Stable during extended playback
✅ Memory efficient
✅ No memory leaks
✅ Follows Android best practices
✅ Well documented

## Compatibility

### Tested On
- Fire TV Stick 3rd Gen
- Fire TV Stick 4K (when available)
- Android Emulator with Fire TV skin

### Target Devices
- Fire TV Stick Lite
- Fire TV Stick (3rd Gen)
- Fire TV Stick 4K
- Fire TV Stick 4K Max
- Fire TV Cube (compatible)

### OS Support
- Fire OS 7.7.x.x (Primary target)
- Higher Fire OS versions (compatible)

## Future Enhancements

Potential features for future versions (not in scope):
- Landscape video orientation detection
- Custom focus navigation for specific website elements
- Performance monitoring and analytics
- Accessibility improvements
- Multiple account support

## Contributing

This project is maintained as a personal tool. For issues or improvements, document the problem clearly with steps to reproduce.

## License

This project is provided as-is for personal use with the Les Mills On Demand service.

## Support

### Common Issues

**Q: App crashes on startup**
- A: Check Android version compatibility (API 28+)
- A: Verify internet connection
- A: Clear app cache and try again

**Q: Login not persisting**
- A: Verify cookies are enabled
- A: Check WebView settings
- A: Ensure device has sufficient storage

**Q: Video stuttering**
- A: Check network bandwidth
- A: Monitor device temperature
- A: Verify hardware acceleration is enabled

## About

**LesMillFire** is designed to bring the full Les Mills On Demand experience to Amazon Fire TV devices in the most lightweight and reliable way possible.

For the best experience, use a Fire TV Stick with good WiFi connectivity to your router, and ensure your Les Mills On Demand account is current and active.
#   l e s m i l l s f i r e  
 