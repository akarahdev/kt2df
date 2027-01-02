import diamondfire.async.startAndAwait
import diamondfire.async.then
import diamondfire.collections.Dictionary
import diamondfire.collections.dictOf
import diamondfire.collections.listOf
import diamondfire.component.DataComponent
import diamondfire.database.BucketKey
import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.item.Item
import diamondfire.math.VDouble
import diamondfire.math.Vec3
import diamondfire.values.Text

@EventHandler
fun onJoin(event: PlayerJoinEvent) {
    val datamapKey = BucketKey<Dictionary<String, Int>>("datamap")
    val itemKey = BucketKey<Item>("item")

    event.player.data()
        .then { bucket ->
            val dict = dictOf<String, Int>()
            dict["abc"] = 10
            dict["def"] = 20

            bucket[datamapKey] = dict
            event.player.sendMessage(Text(bucket[datamapKey]))

            val i = Item("diamond")
            i.set(DataComponent.LORE, listOf(
                Text("676767")
            ))
            bucket[itemKey] = i
            event.player.inventory.addItem(i)

            bucket
        }
        .then { it.unload() }
        .startAndAwait()

    val vec = Vec3(10.0, 50.0, 10.0)
        .with(x = 20.0, z = 30.0)
    event.player.sendMessage(Text(vec))

    val parts = VDouble(0.1) + VDouble(0.2)
    event.player.sendMessage(Text(parts))
}