package diamondfire.values

external fun loc(x: Number, y: Number, z: Number, pitch: Number = 0.0, yaw: Number = 0.0): Location

class Location private constructor(private val _value: String) {

}