import diamondfire.values.Player
import diamondfire.values.loc

fun main() {
    val p = Player("Endistic")
    p.teleport(loc(p.health(), 90.0, 10.0, 0.0, 0.0))
}

