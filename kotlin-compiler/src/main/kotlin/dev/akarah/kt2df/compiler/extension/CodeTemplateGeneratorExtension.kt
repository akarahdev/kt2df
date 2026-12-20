package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.compiler.codegen.TGDispatcherVisitor
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import java.io.File

class CodeTemplateGeneratorExtension : IrGenerationExtension {
    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val generator = TGDispatcherVisitor()
        moduleFragment.acceptVoid(generator)

        File("./templates.txt").writeText(
            generator.templates.map { x -> x.codeJson() }
                .joinToString("\n")
        )
    }
}