package diamondfire.values

import diamondfire.intrinsicImplementation

external fun loc(x: Double ): Location

abstract class Location {
    fun x(): Double {
        intrinsicImplementation()
    }
}