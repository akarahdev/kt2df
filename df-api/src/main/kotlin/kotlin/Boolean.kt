package kotlin

import diamondfire.intrinsics.annotations.ExportAs

@ExportAs("kotlin.Boolean.not")
fun Boolean.not(): Boolean {
    return if(this) { false } else { true }
}