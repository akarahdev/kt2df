plugins {
    kotlin("jvm")
    id("dev.akarah.kt2df")
    application
}

kotlin {
    jvmToolchain(26)

    compilerOptions {
        freeCompilerArgs.add("-Xsuppress-missing-builtins-error")
    }
}

application {
    mainClass = "MainKt"
}

dependencies {
    implementation(project(":df-api"))
}