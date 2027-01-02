import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.intrinsics.annotations.Process
import diamondfire.values.Text

fun execute(func: () -> Unit) {
    func()
}

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    execute {
        event.player().sendMessage(Text("mraow"))
        testProcess()
    }
}

@Process
fun testProcess() {

}