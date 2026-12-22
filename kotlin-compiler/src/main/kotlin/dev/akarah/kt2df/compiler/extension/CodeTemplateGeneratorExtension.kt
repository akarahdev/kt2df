package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.compiler.codegen.TGDispatcher
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.sending.TCServer
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import org.jetbrains.kotlin.utils.addToStdlib.ifNotEmpty
import java.io.File
import kotlin.collections.set

class CodeTemplateGeneratorExtension : IrGenerationExtension {

    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val dispatcher = TGDispatcher()
        moduleFragment.acceptVoid(dispatcher)
        ExtensionCodeStorage.templates.addAll(dispatcher.templates)

        for((key, value) in dispatcher.eventFunctions) {
            if(ExtensionCodeStorage.eventFunctions[key] == null) {
                ExtensionCodeStorage.eventFunctions[key] = mutableListOf()
            }
            ExtensionCodeStorage.eventFunctions[key]!!.addAll(value)
        }
    }
}