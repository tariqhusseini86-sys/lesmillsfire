#!/bin/bash
# Build script for LesMillFire

set -e

echo "LesMillFire - Build Script"
echo "============================"
echo ""

# Detect OS
OS_NAME=$(uname -s)
if [ "$OS_NAME" = "Darwin" ]; then
    GRADLE_CMD="./gradlew"
elif [ "$OS_NAME" = "Linux" ]; then
    GRADLE_CMD="./gradlew"
elif [ "$OS_NAME" = "MINGW64_NT"* ]; then
    GRADLE_CMD="./gradlew.bat"
else
    GRADLE_CMD="./gradlew"
fi

# Parse arguments
BUILD_TYPE=${1:-debug}
CLEAN=${2:-false}

if [ "$CLEAN" = "clean" ]; then
    echo "Cleaning build directory..."
    $GRADLE_CMD clean
fi

echo "Building $BUILD_TYPE APK..."
if [ "$BUILD_TYPE" = "release" ]; then
    $GRADLE_CMD assembleRelease
    echo ""
    echo "✓ Release APK built successfully!"
    echo "Output: app/build/outputs/apk/release/app-release.apk"
else
    $GRADLE_CMD assembleDebug
    echo ""
    echo "✓ Debug APK built successfully!"
    echo "Output: app/build/outputs/apk/debug/app-debug.apk"
fi

echo ""
echo "To install on Fire TV device:"
echo "  adb connect <DEVICE_IP>:5555"
echo "  adb install <APK_PATH>"
