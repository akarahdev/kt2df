package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import org.jetbrains.kotlin.ir.util.kotlinFqName

class CodegenCtx {
    val blocks = mutableListOf<TemplateElement>()

    fun returnVar(): VariableItem {
        return VariableItem("return", VariableItem.Scope.LINE)
    }

    private var tempIdx = 0

    fun tempVar(): VariableItem {
        return VariableItem(
            "t-${++tempIdx}",
            VariableItem.Scope.LINE
        )
    }

    fun allocateAtRuntime(fqName: String): VariableItem {
        val variable = tempVar()


        emit(SetVariable(
            "+=",
            Args.create()
                .singleton("0", VariableItem("allocs", VariableItem.Scope.GAME))
        ))

        this.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", variable)
                .singleton("1", VariableItem("allocs", VariableItem.Scope.GAME))
        ))

        this.emit(SetVariable(
            "CreateDict",
            Args.create()
                .singleton("0", VariableItem("%var(${variable.data})", VariableItem.Scope.GAME))
        ))

        this.emit(SetVariable(
            "SetDictValue",
            Args.create()
                .singleton("0", VariableItem("%var(${variable.data})", VariableItem.Scope.GAME))
                .singleton("1", StringItem("__class"))
                .singleton("2", StringItem(
                    fqName
                ))
        ))
        return variable
    }

    fun localVar(name: String): VariableItem {
        return VariableItem(
            "local-$name",
            VariableItem.Scope.LINE
        )
    }

    fun emit(block: TemplateElement) {
        blocks.add(block)
    }
}