package diamondfire.values

class Location(var x: Number, var y: Number, var z: Number, var pitch: Number = 0.0, var yaw: Number = 0.0) {
    override fun toString(): String {
        return "[$x, $y, $z, $pitch, $yaw]"
    }
}
