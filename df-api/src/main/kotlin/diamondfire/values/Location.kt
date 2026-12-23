package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCoord_ttsvsl

@NoExport
external fun loc(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location

abstract class Location {
    fun x(): Double {
        val out: Double = 0.0
        SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "X", out, this)
        return out
    }
}