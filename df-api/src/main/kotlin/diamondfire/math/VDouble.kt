package diamondfire.math

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetVectorComp_tsvsv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_Vector_svv0snsnsn
import diamondfire.intrinsics.codeblocks.phantom

fun VDouble(x: Double = 0.0): VDouble {
    val out = phantom<VDouble>()
    SET_VARIABLE_Vector_svv0snsnsn(out, x, 0.0, 0.0)
    return out
}

abstract class VDouble {
    fun asNumber(): Double {
        val out: Double = phantom()
        SET_VARIABLE_GetVectorComp_tsvsv("X", out, this.asRawVector())
        return out
    }

    operator fun plus(other: VDouble): VDouble {
        val out: VDouble = phantom()
        SET_VARIABLE_AddVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    operator fun plus(other: Double): VDouble {
        val out: VDouble = phantom()
        val otherVec = VDouble(other)
        SET_VARIABLE_AddVectors_svp2p2(out, this.asRawVector(), otherVec.asRawVector())
        return out
    }

    operator fun minus(other: VDouble): VDouble {
        val out: VDouble = phantom()
        SET_VARIABLE_SubtractVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    operator fun minus(other: Double): VDouble {
        val out: VDouble = phantom()
        val otherVec = VDouble(other)
        SET_VARIABLE_SubtractVectors_svp2p2(out, this.asRawVector(), otherVec.asRawVector())
        return out
    }

    fun asRawVector(): Vector {
        return this as Vector
    }
}

