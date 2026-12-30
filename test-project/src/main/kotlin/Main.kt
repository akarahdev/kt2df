import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.values.Item
import diamondfire.values.Plot
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val p = Plot.get()
    p.wait(10)

    val inv = p.createCustomMenu(6)
    inv.setItemInSlot(Item("diamond"), 1)
    inv.setItemInSlot(Item("diamond"), 2)
    inv.setItemInSlot(Item("diamond"), 3)
    event.player().openInventory(inv)
}