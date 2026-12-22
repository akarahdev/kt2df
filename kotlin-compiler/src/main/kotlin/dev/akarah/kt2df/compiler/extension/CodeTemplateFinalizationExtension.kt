package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.sending.TCServer
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import java.io.File

class CodeTemplateFinalizationExtension(
    val enableOptimizations: Boolean = true
) : IrGenerationExtension {
    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val templates: List<CodeTemplate> = if(enableOptimizations) {
            var templates = ExtensionCodeStorage.templates.toList()
            for(opt in TemplateOptimization.pipeline()) {
                templates = templates.flatMap { opt.optimize(it, templates) }
            }
            templates.map { CodeTemplate("kt2df", "", 1, it) }
        } else {
            ExtensionCodeStorage.templates.map { CodeTemplate("kt2df", "", 1, it) }
        }

        File("./templates.txt").writeText(
            templates.map { x -> x.codeJson() }
                .joinToString("\n")
        )

        TCServer.place(templates)
    }
}