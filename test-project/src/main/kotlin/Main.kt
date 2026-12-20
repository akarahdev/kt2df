import diamondfire.playeraction.sendMessage
import diamondfire.values.Location
import diamondfire.values.text

fun main() {
    val instance = Location(10.0, 50.0, 10.0)
    instance.x += 10;
    instance.y -= 6;
    instance.z *= 2;
    sendMessage(text(instance.toString()))
}