package diamondfire.math

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetVectorComp_tsvsv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetVectorComp_tsvsvsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_Vector_svv0snsnsn
import diamondfire.intrinsics.codeblocks.phantom

fun Vec2(x: Double = 0.0, y: Double = 0.0): Vec2 {
    val out = phantom<Vec2>()
    SET_VARIABLE_Vector_svv0snsnsn(out, x, y, 0.0)
    return out
}

abstract class Vec2 {
    val x: Double
        get() {
            val out: Double = phantom()
            SET_VARIABLE_GetVectorComp_tsvsv("X", out, this.asRawVector())
            return out
        }

    val y: Double
        get() {
            val out: Double = phantom()
            SET_VARIABLE_GetVectorComp_tsvsv("Y", out, this.asRawVector())
            return out
        }

    fun with(x: Double? = null, y: Double? = null): Vec2 {
        val out = this
        if(x != null) {
            SET_VARIABLE_SetVectorComp_tsvsvsn("X", out, out.asRawVector(), x)
        }
        if(y != null) {
            SET_VARIABLE_SetVectorComp_tsvsvsn("Y", out, out.asRawVector(), y)
        }
        return out
    }

    operator fun plus(other: Vec2): Vec2 {
        val out: Vec2 = phantom()
        SET_VARIABLE_AddVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    operator fun minus(other: Vec2): Vec2 {
        val out: Vec2 = phantom()
        SET_VARIABLE_SubtractVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    fun asRawVector(): Vector {
        return this as Vector
    }
}

