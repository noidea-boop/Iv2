plugins {
    id("com.android.application") version "9.5.3" apply false
    // Declared here so the Kotlin Gradle plugin version is aligned with the Compose compiler plugin.
    // AGP 9 has built-in Kotlin, so the separate kotlin-android plugin is no longer used.
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
}
