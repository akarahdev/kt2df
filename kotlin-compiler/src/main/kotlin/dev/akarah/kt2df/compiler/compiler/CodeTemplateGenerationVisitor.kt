package dev.akarah.kt2df.compiler.compiler

import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.util.render
import org.jetbrains.kotlin.ir.visitors.IrVisitor
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import java.io.File

class CodeTemplateGenerationVisitor : IrVisitorVoid() {
    val sb = StringBuilder()
    var indent = 0

    override fun visitElement(element: IrElement) {
        log(element.render())
        indent++
        element.acceptChildrenVoid(this)
        indent--
    }

    fun log(obj: Any) {
        sb.append(" ".repeat(indent)).append(obj.toString()).append('\n')
    }

    fun writeLog() {
        File("./log.txt").writeText(sb.toString())
    }
}