package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.compiler.CodeTemplateGenerationVisitor
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.util.deepCopyWithSymbols
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import org.jetbrains.kotlin.ir.visitors.acceptVoid

class CodeTemplateGeneratorExtension : IrGenerationExtension {
    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val generator = CodeTemplateGenerationVisitor()
        moduleFragment.acceptVoid(generator)
        generator.writeLog()
    }
}