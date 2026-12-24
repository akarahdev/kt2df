package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AlignLoc_tttsvsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_Distance_tsvslsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCoord_ttsvsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCoord_ttsvslsn

@NoExport
external fun loc(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location

abstract class Location {
    var x: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "X", out, this)
            return out
        }
        set(value) {
            SET_VARIABLE_SetCoord_ttsvslsn("Plot Coordinate", "X", this, this, value)
        }

    var y: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Y", out, this)
            return out
        }
        set(value) {
            SET_VARIABLE_SetCoord_ttsvslsn("Plot Coordinate", "Y", this, this, value)
        }

    var z: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Z", out, this)
            return out
        }
        set(value) {
            SET_VARIABLE_SetCoord_ttsvslsn("Plot Coordinate", "Z", this, this, value)
        }

    var pitch: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Pitch", out, this)
            return out
        }
        set(value) {
            SET_VARIABLE_SetCoord_ttsvslsn("Plot Coordinate", "Pitch", this, this, value)
        }

    var yaw: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Yaw", out, this)
            return out
        }
        set(value) {
            SET_VARIABLE_SetCoord_ttsvslsn("Plot Coordinate", "Yaw", this, this, value)
        }

    fun distance(other: Location): Double {
        val out: Double = 0.0
        SET_VARIABLE_Distance_tsvslsl("Distance 3D (X/Y/Z)", out, this, other)
        return out
    }
}