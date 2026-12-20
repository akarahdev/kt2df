plugins {
    kotlin("jvm")
    id("dev.akarah.kt2df")
    application
}

kotlin {
    jvmToolchain(26)

    compilerOptions {
        freeCompilerArgs.add("-Xallow-kotlin-package")
    }
}