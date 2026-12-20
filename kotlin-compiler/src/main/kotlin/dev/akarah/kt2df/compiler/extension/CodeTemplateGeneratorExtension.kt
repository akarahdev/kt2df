package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import dev.akarah.kt2df.compiler.compiler.codegen.TGExprCodegen
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import java.io.File

class CodeTemplateGeneratorExtension : IrGenerationExtension {
    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val templates: List<CodeTemplate> = moduleFragment.files
            .flatMap { it.declarations }
            .filterIsInstance<IrSimpleFunction>()
            .filter { x -> x.body != null }
            .map { function ->
                val ctx = CodegenCtx()
                val body = function.body!!

                ctx.emit(Function(function.name.identifier))

                body.accept(TGExprCodegen(), ctx)

                CodeTemplate(
                    "kt2df",
                    "h",
                    1,
                    CodeData(ctx.blocks)
                )
            }

        File("./templates.txt").writeText(
            templates.map { x -> x.codeJson() }
                .joinToString("\n")
        )
    }
}