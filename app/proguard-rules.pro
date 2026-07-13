# Keep WebView-related classes
-keep class android.webkit.** { *; }
-keep class androidx.webkit.** { *; }

# Keep main activity
-keep class com.lesmillsfire.MainActivity { *; }

# Keep all Kotlin metadata
-keepclassmembers class **$WhenMappings {
    <fields>;
}

# Preserve line numbers for debugging
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
