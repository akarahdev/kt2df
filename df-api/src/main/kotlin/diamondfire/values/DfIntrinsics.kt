package diamondfire.values

class Df<T> private constructor() {
}

external fun dfloc(x: Number, y: Number, z: Number, pitch: Number = 0.0, yaw: Number = 0.0): Df<Location>

fun dflocconv(loc: Location): Df<Location> {
    return dfloc(loc.x, loc.y, loc.z, loc.pitch, loc.yaw)
}

external fun dftext(contents: String): Df<Text>

fun dftextconv(text: Text): Df<Text> {
    return dftext(text.expression)
}

external fun <T> dflist(): Df<List<T>>