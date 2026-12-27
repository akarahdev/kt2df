import diamondfire.events.EventHandler
import diamondfire.events.player.PlayerCommandEvent
import diamondfire.events.player.PlayerJoinEvent
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Remove_
import diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnArmorStand_tslscsisisisisisi
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_LastEntity_
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_
import diamondfire.values.Attribute
import diamondfire.values.Player
import diamondfire.values.Text
import diamondfire.values.loc

// Checks that optimized code still does the right thing in-game. Every message should match the comment next to it.
//
// Comment out the handlers in Main.kt first, since every file gets its own Join and Command event.
// Spawning the armor stand in test 6 needs Mythic.
//
// 1. Join the plot for tests 1 to 4.
// 2. Run any @command for tests 5 to 8, twice in a row, since singletons are only created the first time.
//
// The tests are split up because very long events aren't optimized as much.

interface Shape {
    fun area(): Int
}

class Square(val size: Int) : Shape {
    override fun area(): Int = size * size
}

class Rectangle(val width: Int, val height: Int) : Shape {
    override fun area(): Int = width * height
}

fun areaOf(shape: Shape): Int = shape.area()

@EventHandler
fun selectionTests(event: PlayerJoinEvent) {
    val p = event.player()
    val nobody = Player("kt2df_nobody")

    // 1: selecting once around a loop
    for(i in 1..3) {
        p.sendMessage(Text("1: loop " + i))             // 1: loop 1, then 2, then 3
    }

    // 2: a loop that changes something else as well
    var sum = 0
    for(i in 1..4) {
        sum += i
        p.sendMessage(Text("2: sum " + sum))            // 2: sum 1, then 3, then 6, then 10
    }
    p.sendMessage(Text("2: total " + sum))              // 2: total 10

    // 3: the variable still has to change while nobody can be messaged
    var tries = 0
    while(tries < 3) {
        tries += 1
        nobody.sendMessage(Text("3: WRONG, nobody should see this"))
    }
    p.sendMessage(Text("3: tries " + tries))            // 3: tries 3

    // 4: code is skipped while an offline player is selected
    var found = 0
    SELECT_OBJECT_PlayerName_p1("kt2df_nobody")
    found = 1
    SELECT_OBJECT_Reset_()
    if(found == 1) {
        p.sendMessage(Text("4: WRONG, online"))
    } else {
        p.sendMessage(Text("4: offline"))               // 4: offline
    }
}

@EventHandler
fun actionTests(event: PlayerCommandEvent) {
    val p = event.player()
    val nobody = Player("kt2df_nobody")

    // 5: going straight from an offline player to an online one
    nobody.sendMessage(Text("5: WRONG, nobody should see this"))
    p.sendMessage(Text("5: still here"))                // 5: still here

    // 6: switching from an entity to a player and back, which also removes the armor stand again
    GAME_ACTION_SpawnArmorStand_tslscsisisisisisi("Visible", loc(5.0, 55.0, 5.0))
    val name = p.name
    val message = Text("6: switched")
    SELECT_OBJECT_LastEntity_()
    SELECT_OBJECT_PlayerName_p1(name)
    PLAYER_ACTION_SendMessage_tttp1("Regular", "Add spaces", "True", message) // 6: switched
    SELECT_OBJECT_LastEntity_()
    ENTITY_ACTION_Remove_()
    SELECT_OBJECT_Reset_()

    // 7: singletons, and several actions in a row
    p.setAttribute(Attribute.MAX_HEALTH, 30.0)          // You should have 15 hearts
    p.setAttribute(Attribute.ATTACK_SPEED, 1024.0)      // No attack cooldown
    p.sendMessage(Text("7: 15 hearts"))                 // 7: 15 hearts

    // 8: virtual calls and objects
    p.sendMessage(Text("8: square " + areaOf(Square(4))))         // 8: square 16
    p.sendMessage(Text("8: rectangle " + areaOf(Rectangle(3, 5)))) // 8: rectangle 15
}
