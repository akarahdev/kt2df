package kotlin

import diamondfire.intrinsics.annotations.ExportAs
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_StringLength_svst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_String_tsvp2p2
import diamondfire.intrinsics.codeblocks.phantom
import diamondfire.values.gval

@ExportAs("kotlin.String.plus")
fun String.plus(other: Any): String {
    val out: String = phantom()
    SET_VARIABLE_String_tsvp2p2("No spaces", out, this, other)
    return out
}

@ExportAs("kotlin.String.<get-length>")
fun String.length(): Int{
    val out: Int = phantom()
    SET_VARIABLE_StringLength_svst(out, this)
    return out
}
