package dev.akarah.kt2df.compiler

import org.jetbrains.kotlin.compiler.plugin.AbstractCliOption
import org.jetbrains.kotlin.compiler.plugin.CliOption
import org.jetbrains.kotlin.compiler.plugin.CommandLineProcessor
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.config.CompilerConfigurationKey
import java.io.File

/** Reads the options that the Gradle plugin passes to the compiler plugin. */
class Kt2dfCommandLineProcessor : CommandLineProcessor {
    companion object {
        val STORAGE_DIR = CompilerConfigurationKey.create<File>("kt2df storage directory")

        val PROJECT_DIR = CompilerConfigurationKey.create<File>("kt2df project directory")

        private val STORAGE_DIR_OPTION = CliOption(
            optionName = "storageDir",
            valueDescription = "<path>",
            description = "Directory that the compiled templates of each file are saved to",
        )
        private val PROJECT_DIR_OPTION = CliOption(
            optionName = "projectDir",
            valueDescription = "<path>",
            description = "Directory that source paths are relative to in the storage directory",
        )
    }

    override val pluginId: String = "dev.akarah.kt2df"
    override val pluginOptions: Collection<AbstractCliOption> = listOf(STORAGE_DIR_OPTION, PROJECT_DIR_OPTION)

    override fun processOption(option: AbstractCliOption, value: String, configuration: CompilerConfiguration) {
        when(option) {
            STORAGE_DIR_OPTION -> configuration.put(STORAGE_DIR, File(value))
            PROJECT_DIR_OPTION -> configuration.put(PROJECT_DIR, File(value))
        }
    }
}
