@echo off
REM Build script for LesMillFire (Windows)

echo LesMillFire - Build Script
echo ============================
echo.

setlocal enabledelayedexpansion

set BUILD_TYPE=%1
if "%BUILD_TYPE%"=="" (
    set BUILD_TYPE=debug
)

set CLEAN_BUILD=%2
if "%CLEAN_BUILD%"=="clean" (
    echo Cleaning build directory...
    call gradlew.bat clean
)

echo Building %BUILD_TYPE% APK...
if "%BUILD_TYPE%"=="release" (
    call gradlew.bat assembleRelease
    echo.
    echo Release APK built successfully!
    echo Output: app\build\outputs\apk\release\app-release.apk
) else (
    call gradlew.bat assembleDebug
    echo.
    echo Debug APK built successfully!
    echo Output: app\build\outputs\apk\debug\app-debug.apk
)

echo.
echo To install on Fire TV device:
echo   adb connect DEVICE_IP:5555
echo   adb install APK_PATH

endlocal
