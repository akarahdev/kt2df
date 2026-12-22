package dev.akarah.kt2df.compiler

import dev.akarah.kt2df.compiler.extension.CodeTemplateFinalizationExtension
import dev.akarah.kt2df.compiler.extension.CodeTemplateGeneratorExtension
import dev.akarah.kt2df.compiler.extension.IrDumpExtension
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar
import org.jetbrains.kotlin.config.CompilerConfiguration

class PluginRegistrar : CompilerPluginRegistrar() {
    override val pluginId: String = "dev.akarah.kt2df"
    override val supportsK2: Boolean = true

    companion object {
        lateinit var configuration: CompilerConfiguration
    }

    override fun ExtensionStorage.registerExtensions(configuration: CompilerConfiguration) {
        PluginRegistrar.configuration = configuration

        IrGenerationExtension.registerExtension(IrDumpExtension())
        IrGenerationExtension.registerExtension(CodeTemplateGeneratorExtension())
        IrGenerationExtension.registerExtension(CodeTemplateFinalizationExtension())
    }
}
