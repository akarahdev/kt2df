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
    val modes = mapOf(
        "kotlin.Byte" to "Floor result",
        "kotlin.Short" to "Floor result",
        "kotlin.Char" to "Floor result",
        "kotlin.Int" to "Floor result",
        "kotlin.Long" to "Floor result",
        "kotlin.Float" to "Default",
        "kotlin.Double" to "Default"
    )
    for(clazz in listOf(
        "kotlin.Int", "kotlin.Long", "kotlin.Byte", "kotlin.Short", "kotlin.Char",
        "kotlin.Float", "kotlin.Double"
    )) {
        register("$clazz.plus") {
            setVar("+", args { singleton(returnIn); plural(params); })
        }
        register("$clazz.minus") {
            setVar("-", args { singleton(returnIn); plural(params); })
        }
        register("$clazz.times") {
            setVar("x", args { singleton(returnIn); plural(params); })
        }
        register("$clazz.div") {
            setVar("/", args {
                singleton(blockTag("Division Mode", modes[clazz]!!));
                singleton(returnIn);
                plural(params);
            })
        }
        register("$clazz.rem") {
            setVar("%", args { singleton(returnIn); plural(params); })
        }
        register("$clazz.inc") {
            setVar("+", args { singleton(returnIn); plural(params[0], num(1)); })
        }
        register("$clazz.dec") {
            setVar("-", args { singleton(returnIn); plural(params[0], num(1)); })
        }
        register("$clazz.unaryMinus") {
            setVar("x", args { singleton(returnIn); plural(params[0], num(-1)); })
        }
        register("$clazz.toString") {
            setVar("String", args { singleton(returnIn); plural(params[0]); })
        }
        register("$clazz.toInt") {
            setVar("RoundNumber", args {
                singleton(blockTag("Round Mode", "Nearest"))
                singleton(returnIn)
                singleton(params[0])
            })
        }
        register("$clazz.toDouble") {}
    }


}