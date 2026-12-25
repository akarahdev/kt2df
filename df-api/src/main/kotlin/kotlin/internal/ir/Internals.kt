package kotlin.internal.ir

import diamondfire.intrinsics.codeblocks.BRACKET_Close_Norm
import diamondfire.intrinsics.codeblocks.BRACKET_Open_Norm
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap1

fun EQEQ(a: Any, b: Any): Boolean {
    var out = false
    IF_VARIABLE_eq_sap1(a, b)
    BRACKET_Open_Norm()
    out = true
    BRACKET_Close_Norm()
    return out
}

// always true, there are no references!!
fun EQEQEQ(a: Any, b: Any): Boolean {
    return true
}