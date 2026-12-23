package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.CodeBlock
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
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
        val templates: MutableList<CodeTemplate> = mutableListOf()

        val coreTemplates: List<CodeTemplate> = if(enableOptimizations) {
            var templates = ExtensionCodeStorage.templates.toList()
            val entryPoints = ExtensionCodeStorage.eventFunctions
                .filterKeys { it in ExtensionCodeStorage.eventTypeMap }
                .values.flatten().toSet()
            for(opt in TemplateOptimization.pipeline(entryPoints)) {
                templates = opt.optimizeAll(templates)
            }
            templates.map { CodeTemplate("kt2df", "", 1, it) }
        } else {
            ExtensionCodeStorage.templates.map { CodeTemplate("kt2df", "", 1, it) }
        }

        templates.addAll(coreTemplates)

        for((key, value) in ExtensionCodeStorage.eventFunctions) {
            if(!ExtensionCodeStorage.eventTypeMap.containsKey(key)) {
                continue
            }

            val blocks = mutableListOf<TemplateElement>()
            blocks.add(ExtensionCodeStorage.eventTypeMap[key]!!)

            for(func in value) {
                blocks.add(CallFunction(
                    func,
                    Args.create()
                        .singleton("return", VariableItem("_", VariableItem.Scope.LINE))
                        .singleton("local-<event>", NumberItem("0"))
                ))
            }

            templates.add(CodeTemplate(
                "kt2df",
                "",
                1,
                CodeData(blocks)
            ))
        }

        File("./templates.txt").writeText(
            templates.map { x -> x.codeJson() }
                .joinToString("\n")
        )

        TCServer.place(templates)
    }
}