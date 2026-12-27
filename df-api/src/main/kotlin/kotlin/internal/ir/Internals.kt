package kotlin.internal.ir

import diamondfire.intrinsics.annotations.ExportAs
import diamondfire.intrinsics.codeblocks.BRACKET_Close_Norm
import diamondfire.intrinsics.codeblocks.BRACKET_Open_Norm
import diamondfire.intrinsics.codeblocks.CONTROL_EndAllThreads_t
import diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_ttttt
import diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_tttttp1
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap1
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Kick_
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_AllPlayers_
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_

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

fun <T> CHECK_NOT_NULL(a: T?): T & Any {
    if(a == null) {
        CONTROL_PrintDebug_tttttp1(
            "Developer",
            "Add Spaces",
            "None",
            "Error",
            "Error",
            "Value was null when should not be null :("
        )
        SELECT_OBJECT_AllPlayers_()
        PLAYER_ACTION_Kick_()
        SELECT_OBJECT_Reset_()
    }
    return a as (T & Any)
}