plugins {
    kotlin("jvm") version "2.5.0"
    `java-gradle-plugin`
}

group = "dev.akarah.kt2df"
version = "0.1.0"

kotlin {
    jvmToolchain(26)
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin-api:2.5.0")
}

gradlePlugin {
    plugins {
        create("kt2df") {
            id = "dev.akarah.kt2df"
            implementationClass = "dev.akarah.kt2df.gradle.Kt2dfGradlePlugin"
        }
    }
}

// Bake the coordinates of the compiler plugin into the Gradle plugin.
val generateBuildConfig by tasks.registering {
    val outDir = layout.buildDirectory.dir("generated/buildConfig")
    val group = project.group.toString()
    val version = project.version.toString()
    inputs.property("group", group)
    inputs.property("version", version)
    outputs.dir(outDir)
    doLast {
        val file = outDir.get().file("dev/akarah/kt2df/gradle/BuildConfig.kt").asFile
        file.parentFile.mkdirs()
        file.writeText(
            """
            |package dev.akarah.kt2df.gradle
            |
            |internal object BuildConfig {
            |    const val COMPILER_PLUGIN_ID = "dev.akarah.kt2df"
            |    const val COMPILER_PLUGIN_GROUP = "$group"
            |    const val COMPILER_PLUGIN_ARTIFACT = "kotlin-compiler"
            |    const val COMPILER_PLUGIN_VERSION = "$version"
            |}
            |""".trimMargin()
        )
    }
}

kotlin.sourceSets.main {
    kotlin.srcDir(generateBuildConfig)
}
