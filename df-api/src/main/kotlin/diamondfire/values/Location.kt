package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport

@NoExport
external fun loc(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location

@NoExport
abstract class Location {
    fun x(): Double {
        intrinsicImplementation()
    }
}