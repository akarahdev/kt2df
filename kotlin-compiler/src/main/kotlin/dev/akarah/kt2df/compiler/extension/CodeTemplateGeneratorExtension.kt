package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.compiler.codegen.TGDispatcher
import kotlinx.serialization.json.Json
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import java.io.File

class CodeTemplateGeneratorExtension(val storageDir: File) : IrGenerationExtension {

    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val dispatcher = TGDispatcher()
        moduleFragment.acceptVoid(dispatcher)

        for(file in dispatcher.storage) {
            file.save(storageDir)
        }

        /*

         */

        /*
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
         */

        /*
        TCServer.place(templates)
         */
    }
}