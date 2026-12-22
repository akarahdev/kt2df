package kotlin

import diamondfire.intrinsics.annotations.ExportAs

@ExportAs("kotlin.Int.rangeTo")
fun Int.rangeTo(to: Int): IntRange {
    return IntRange(this, to)
}