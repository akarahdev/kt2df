package kotlin

import diamondfire.intrinsics.annotations.ExportAs

@ExportAs("kotlin.Int.rangeTo")
fun Int.rangeTo(to: Int): IntRange {
    return IntRange(this, to)
}

public infix fun Int.until(to: Int): IntRange {
    if (to <= Int.MIN_VALUE) return IntRange.EMPTY
    return this .. (to - 1).toInt()
}