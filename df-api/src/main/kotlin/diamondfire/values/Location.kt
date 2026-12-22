package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.setvariable.setVarGetCoord

@NoExport
external fun loc(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location

abstract class Location {
    fun x(): Double {
        return setVarGetCoord(this, "X")
    }

    fun y(): Double {
        return setVarGetCoord(this, "Y")
    }

    fun z(): Double {
        return setVarGetCoord(this, "Z")
    }

    fun pitch(): Double {
        return setVarGetCoord(this, "Pitch")
    }

    fun yaw(): Double {
        return setVarGetCoord(this, "Yaw")
    }
}