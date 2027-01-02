package diamondfire.math

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetVectorComp_tsvsv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetVectorComp_tsvsvsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_Vector_svv0snsnsn
import diamondfire.intrinsics.codeblocks.phantom

fun Vec3(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0): Vec3 {
    val out = phantom<Vec3>()
    SET_VARIABLE_Vector_svv0snsnsn(out, x, y, z)
    return out
}

abstract class Vec3 {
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

    val z: Double
        get() {
            val out: Double = phantom()
            SET_VARIABLE_GetVectorComp_tsvsv("Z", out, this.asRawVector())
            return out
        }

    fun with(x: Double? = null, y: Double? = null, z: Double? = null): Vec3 {
        val out = this
        if(x != null) {
            SET_VARIABLE_SetVectorComp_tsvsvsn("X", out, out.asRawVector(), x)
        }
        if(y != null) {
            SET_VARIABLE_SetVectorComp_tsvsvsn("Y", out, out.asRawVector(), y)
        }
        if(z != null) {
            SET_VARIABLE_SetVectorComp_tsvsvsn("Z", out, out.asRawVector(), z)
        }
        return out
    }

    operator fun plus(other: Vec3): Vec3 {
        val out: Vec3 = phantom()
        SET_VARIABLE_AddVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    operator fun minus(other: Vec3): Vec3 {
        val out: Vec3 = phantom()
        SET_VARIABLE_SubtractVectors_svp2p2(out, this.asRawVector(), other.asRawVector())
        return out
    }

    fun asRawVector(): Vector {
        return this as Vector
    }
}

