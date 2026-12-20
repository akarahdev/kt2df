package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import org.jetbrains.kotlin.ir.visitors.acceptVoid

class TGDispatcherVisitor(
    val templates: MutableList<CodeTemplate> = mutableListOf()
) : IrVisitorVoid() {
    override fun visitElement(element: IrElement) {
        element.acceptChildrenVoid(this)
    }

    override fun visitSimpleFunction(declaration: IrSimpleFunction) {
        val bb = TGBlockBuilderVisitor()

        declaration.acceptVoid(bb)

        val template = CodeTemplate(
            "kt2df",
            declaration.symbol.owner.name.identifier,
            1,
            CodeData(bb.codeblocks)
        )

        templates.add(template)
    }
}