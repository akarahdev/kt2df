pluginManagement {
    // Gradle plugin that registers the kt2df compiler plugin with Kotlin compilations.
    includeBuild("gradle-plugin")
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenCentral()
    }
}

plugins {
    // Use the Foojay Toolchains plugin to automatically download JDKs required by subprojects.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

// The compiler plugin. As an included build, `dev.akarah.kt2df:kotlin-compiler` is
// substituted with this project wherever it is requested (e.g. by the Gradle plugin).
includeBuild("kotlin-compiler")

include(":test-project")

rootProject.name = "kt2df"

include("df-api")