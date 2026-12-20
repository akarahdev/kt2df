import diamondfire.values.loc
import diamondfire.values.text
import other.computeThing

fun computeSlop(): Int {
    return (1 / 10) * 5 + computeThing();
}

fun runMessage() {
    diamondfire.playeraction.sendMessage(text("meow"))
    diamondfire.playeraction.teleport(loc(20.0, 50.0, 20.0))
}