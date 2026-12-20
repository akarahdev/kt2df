package kotlin

import diamondfire.ExportAs

@ExportAs("kotlin.Int.rangeTo")
fun Int.rangeTo(to: Int): IntRange {
    return IntRange(this, to)
}