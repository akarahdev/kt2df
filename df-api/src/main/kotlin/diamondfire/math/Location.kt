package diamondfire.math

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_Distance_tsvslsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCoord_ttsvsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetAllCoords_tsvv1snsnsnsnsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCoord_ttsvslsn
import diamondfire.intrinsics.codeblocks.phantom

fun Location(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location {
    val out: Location = phantom()
    SET_VARIABLE_SetAllCoords_tsvv1snsnsnsnsn(
        "Plot coordinates",
        out,
        x,
        y,
        z,
        pitch,
        yaw
    )
    return out
}

abstract class Location {
    val x: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "X", out, this)
            return out
        }

    val y: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Y", out, this)
            return out
        }

    val z: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Z", out, this)
            return out
        }

    val pitch: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Pitch", out, this)
            return out
        }

    val yaw: Double
        get() {
            val out: Double = 0.0
            SET_VARIABLE_GetCoord_ttsvsl("Plot coordinate", "Yaw", out, this)
            return out
        }

    fun withX(x: Double): Location {
        val out = this
        SET_VARIABLE_SetCoord_ttsvslsn("Plot coordinate", "X", out, this, x)
        return out
    }

    fun withY(y: Double): Location {
        val out = this
        SET_VARIABLE_SetCoord_ttsvslsn("Plot coordinate", "Y", out, this, y)
        return out
    }

    fun withZ(z: Double): Location {
        val out = this
        SET_VARIABLE_SetCoord_ttsvslsn("Plot coordinate", "Z", out, this, z)
        return out
    }

    fun withPitch(pitch: Double): Location {
        val out = this
        SET_VARIABLE_SetCoord_ttsvslsn("Plot coordinate", "Pitch", out, this, pitch)
        return out
    }

    fun withYaw(yaw: Double): Location {
        val out = this
        SET_VARIABLE_SetCoord_ttsvslsn("Plot coordinate", "Yaw", out, this, yaw)
        return out
    }

    fun with(x: Double? = null, y: Double? = null, z: Double? = null, pitch: Double? = null, yaw: Double? = null): Location {
        var out = this
        if(x != null) {
            out = this.withX(x)
        }
        if(y != null) {
            out = this.withY(y)
        }
        if(z != null) {
            out = this.withZ(z)
        }
        if(pitch != null) {
            out = this.withPitch(pitch)
        }
        if(yaw != null) {
            out = this.withYaw(yaw)
        }
        return out
    }

    fun distance(other: Location): Double {
        val out: Double = phantom()
        SET_VARIABLE_Distance_tsvslsl("Distance 3D (X/Y/Z)", out, this, other)
        return out
    }
}