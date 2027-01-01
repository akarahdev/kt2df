import diamondfire.collections.Box
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Text

class TestClass {

}

class TestClass2 {

}

fun g(): Any {
    return TestClass()
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val p = event.player()
    for(idx in 1..10) {
        when(idx) {
            3, 6, 9 -> {
                p.sendMessage(Text("3 6 or 9: $idx"))
            }
            5 -> {
                p.sendMessage(Text("continuing at $idx"))
                continue
                p.sendMessage(Text("$idx this should not be read"))
            }
            7 -> {
                p.sendMessage(Text("breaking out early at $idx"))
                break
            }
            else -> {
                p.sendMessage(Text("fallback: $idx"))
            }
        }
    }
}