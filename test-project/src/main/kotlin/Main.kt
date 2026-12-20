import diamondfire.values.Location
import diamondfire.values.Player
import diamondfire.values.Text

fun main() {
    onJoin(Player(""))
}

fun onJoin(player: Player) {
    player.teleport(Location(20.0, 50.0, 20.0))
    player.sendMessage(Text("Welcome!"))
}

