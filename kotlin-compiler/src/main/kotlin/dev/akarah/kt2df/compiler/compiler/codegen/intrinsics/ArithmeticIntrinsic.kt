package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import kotlin.math.exp

object ArithmeticIntrinsic : CallIntrinsicProvider {
    override fun map(
        expression: IrCall,
        data: CodegenCtx,
        params: List<VarItem>,
        returnIn: VariableItem
    ): VarItem? {
        if(expression.symbol.owner.parent.kotlinFqName.asString() == "kotlin.Int"
            || expression.symbol.owner.parent.kotlinFqName.asString() == "kotlin.Double") {
            val out = data.tempVar()
            when(expression.symbol.owner.name.identifier) {
                "plus" -> data.emit(SetVariable(
                    "+",
                    Args.create()
                        .singleton("0", out)
                        .plural("1", params)
                ))
                "minus" -> data.emit(SetVariable(
                    "-",
                    Args.create()
                        .singleton("0", out)
                        .plural("1", params)
                ))
                "times" -> data.emit(SetVariable(
                    "x",
                    Args.create()
                        .singleton("0", out)
                        .plural("1", params)
                ))
                "div" -> data.emit(SetVariable(
                    "/",
                    Args.create()
                        .singleton("0", out)
                        .plural("1", params)
                ))
                "rem" -> data.emit(SetVariable(
                    "%",
                    Args.create()
                        .singleton("0", out)
                        .plural("1", params)
                ))
                "inc" -> data.emit(SetVariable(
                    "+",
                    Args.create()
                        .singleton("0", out)
                        .singleton("1", params[0])
                        .singleton("2", NumberItem("1"))
                ))
                "dec" -> data.emit(SetVariable(
                    "-",
                    Args.create()
                        .singleton("0", out)
                        .singleton("1", params[0])
                        .singleton("2", NumberItem("1"))
                ))
                else -> TODO("Unsupported function on int ${expression.render()}")
            }
            return out

        }
        return null
    }

}