package diamondfire.values

import diamondfire.math.Location

interface Selection {
    fun teleport(loc: Location)
}