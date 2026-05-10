-keep class com.example.game2048.** { *; }
-keep interface com.example.game2048.** { *; }

# Keep Kotlin metadata
-keepattributes *Annotation*

# Jetpack Compose
-keep class androidx.compose.** { *; }
