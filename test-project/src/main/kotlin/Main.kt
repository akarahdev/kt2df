import diamondfire.values.Location
import diamondfire.values.Player
import diamondfire.values.Selection
import diamondfire.values.Text

fun main() {
    onJoin(Player(""))
}

fun spawn(target: Selection) {
    target.teleport(Location(20.0, 50.0, 20.0))
}

fun onJoin(player: Player) {
    spawn(player);
    player.sendMessage(Text("Welcome!"))
}

