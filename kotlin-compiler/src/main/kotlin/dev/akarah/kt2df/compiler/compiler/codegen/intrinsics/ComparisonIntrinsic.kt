package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics

import dev.akarah.kt2df.compiler.compiler.codegen.ifVar
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args

fun IntrinsicRegistry.comparisons() {
    register("kotlin.internal.ir.greater") {
        setVar("=", args { singleton(returnIn); singleton(FALSE) })
        ifVar(">", args { singleton(params[0]); singleton(params[1]) }) {
            setVar("=", args { singleton(returnIn); singleton(TRUE) })
        }
    }
    register("kotlin.internal.ir.greaterOrEqual") {
        setVar("=", args { singleton(returnIn); singleton(FALSE) })
        ifVar(">=", args { singleton(params[0]); singleton(params[1]) }) {
            setVar("=", args { singleton(returnIn); singleton(TRUE) })
        }
    }
    register("kotlin.internal.ir.less") {
        setVar("=", args { singleton(returnIn); singleton(FALSE) })
        ifVar("<", args { singleton(params[0]); singleton(params[1]) }) {
            setVar("=", args { singleton(returnIn); singleton(TRUE) })
        }
    }
    register("kotlin.internal.ir.lessOrEqual") {
        setVar("=", args { singleton(returnIn); singleton(FALSE) })
        ifVar("<=", args { singleton(params[0]); singleton(params[1]) }) {
            setVar("=", args { singleton(returnIn); singleton(TRUE) })
        }
    }
}