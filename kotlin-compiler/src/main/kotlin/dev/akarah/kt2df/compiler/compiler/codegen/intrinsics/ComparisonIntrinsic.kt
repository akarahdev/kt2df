package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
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

object ComparisonIntrinsic : CallIntrinsicProvider {
    override fun map(
        expression: IrCall,
        data: CodegenCtx,
        params: List<VarItem>,
        returnIn: VariableItem
    ): VarItem? {
        val out = data.tempVar()
        data.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", out)
                .singleton("1", NumberItem("0"))
        ))
        when(expression.symbol.owner.kotlinFqName.asString()) {
            "kotlin.internal.ir.greater" -> data.emit(IfVariable(
                ">",
                Args.create()
                    .singleton("0", params[0])
                    .singleton("1", params[1]),
                "NOT"
            ))
            "kotlin.internal.ir.greaterOrEqual" -> data.emit(IfVariable(
                ">=",
                Args.create()
                    .singleton("0", params[0])
                    .singleton("1", params[1]),
                "NOT"
            ))
            "kotlin.internal.ir.less" -> data.emit(IfVariable(
                "<",
                Args.create()
                    .singleton("0", params[0])
                    .singleton("1", params[1]),
                "NOT"
            ))
            "kotlin.internal.ir.lessOrEqual" -> data.emit(IfVariable(
                "<=",
                Args.create()
                    .singleton("0", params[0])
                    .singleton("1", params[1]),
                "NOT"
            ))
            else -> return null
        }
        data.emit(Bracket(Bracket.Direction.OPEN, Bracket.Kind.NORMAL))
        data.emit(SetVariable(
            "=",
            Args.create()
                .singleton("0", out)
                .singleton("1", NumberItem("1"))
        ))
        data.emit(Bracket(Bracket.Direction.CLOSE, Bracket.Kind.NORMAL))
        return out
    }

}