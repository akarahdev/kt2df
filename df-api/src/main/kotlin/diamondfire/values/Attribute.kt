package diamondfire.values

import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MiscAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MiscAttribute_ttsn

interface Attribute {
    companion object {
        val SCALE: Attribute = ScaleAttribute()
    }

    fun applyToPlayer(player: Player, value: Double)
    fun applyToEntity(entity: Entity, value: Double)
}

internal class ScaleAttribute : Attribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_MiscAttribute_ttsn("Scale", "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_MiscAttribute_ttsn("Scale", "Direct", value)
        entity.deselect()
    }
}