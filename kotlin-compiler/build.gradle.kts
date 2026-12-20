plugins {
    kotlin("jvm") version "2.5.0"
}

group = "dev.akarah.kt2df"
version = "0.1.0"

kotlin {
    jvmToolchain(26)
    compilerOptions {
        optIn.add("org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi")
    }
}

dependencies {
    compileOnly("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.5.0")
}
