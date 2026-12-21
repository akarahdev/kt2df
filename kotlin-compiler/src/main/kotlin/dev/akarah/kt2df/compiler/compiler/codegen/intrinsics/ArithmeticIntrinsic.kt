package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.codetemplate.block.SetVariable
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VariableItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.render
import kotlin.math.exp

fun IntrinsicRegistry.arithmetic() {
    register("kotlin.Int.plus") {
        setVar("+", args { singleton(returnIn); plural(params); })
    }
    register("kotlin.Int.minus") {
        setVar("-", args { singleton(returnIn); plural(params); })
    }
    register("kotlin.Int.times") {
        setVar("x", args { singleton(returnIn); plural(params); })
    }
    register("kotlin.Int.div") {
        setVar("/", args { singleton(returnIn); plural(params); })
    }
    register("kotlin.Int.rem") {
        setVar("%", args { singleton(returnIn); plural(params); })
    }
    register("kotlin.Int.inc") {
        setVar("+", args { singleton(returnIn); plural(params[0], num(1)); })
    }
}