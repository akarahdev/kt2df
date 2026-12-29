package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.compiler.codegen.TGDispatcher
import kotlinx.serialization.json.Json
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import org.jetbrains.kotlin.ir.visitors.transformChildrenVoid
import java.io.File

class CodeTemplateGeneratorExtension(val storageDir: File, val projectDir: File) : IrGenerationExtension {

    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val dispatcher = TGDispatcher()

        moduleFragment.transformChildrenVoid(ClosureLowering(pluginContext))
        moduleFragment.acceptVoid(dispatcher)

        for(file in dispatcher.storage) {
            file.save(storageDir, projectDir)
        }

        /*

         */

        /*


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