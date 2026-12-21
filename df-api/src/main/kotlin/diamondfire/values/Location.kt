package diamondfire.values

import diamondfire.intrinsicImplementation

external fun loc(x: Double = 0.0, y: Double = 0.0, z: Double = 0.0, pitch: Double = 0.0, yaw: Double = 0.0): Location

abstract class Location {
    fun x(): Double {
        intrinsicImplementation()
    }
}