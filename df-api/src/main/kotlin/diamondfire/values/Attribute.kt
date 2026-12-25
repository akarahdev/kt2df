package diamondfire.values

import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_CombatAttribute_ttsn
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_FallingAttribute_ttsn
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_HealthAttribute_ttsn
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_KBAttribute_ttsn
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MiscAttribute_ttsn
import diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MovementAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_CombatAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_FallingAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_HealthAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_KBAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MiscAttribute_ttsn
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MovementAttribute_ttsn


interface SelectionAttribute : PlayerAttribute, EntityAttribute {}

interface PlayerAttribute {
    fun applyToPlayer(player: Player, value: Double)
}

interface EntityAttribute {
    fun applyToEntity(entity: Entity, value: Double)
}

interface Attribute {
    companion object {
        val MAX_HEALTH: SelectionAttribute = HealthAttribute("Maximum health")
        val MAX_ABSORPTION: SelectionAttribute = HealthAttribute("Maximum absorption health")
        val ARMOR: SelectionAttribute = HealthAttribute("Armor")
        val ARMOR_TOUGHNESS: SelectionAttribute = HealthAttribute("Armor toughness")

        val ATTACK_DAMAGE: SelectionAttribute = CombatAttribute("Attack damage")
        val ATTACK_SPEED: SelectionAttribute = CombatAttribute("Attack speed")
        val SWEEPING_DAMAGE_RATIO: SelectionAttribute = CombatAttribute("Sweeping damage ratio")

        val KNOCKBACK_RESISTANCE: SelectionAttribute = KnockbackAttribute("Knockback resistance")
        val EXPLOSION_KNOCKBACK_RESISTANCE: SelectionAttribute = KnockbackAttribute("Explosion knockback resistance")

        val WALKING_SPEED: SelectionAttribute = MovementAttribute("Walking speed")
        val FLYING_SPEED: SelectionAttribute = MovementAttribute("Flying speed")
        val JUMP_STRENGTH: SelectionAttribute = MovementAttribute("Jump strength")
        val SNEAKING_SPEED: SelectionAttribute = MovementAttribute("Sneaking speed")
        val STEP_HEIGHT: SelectionAttribute = MovementAttribute("Step height")
        val MOVEMENT_EFFICIENCY: SelectionAttribute = MovementAttribute("Movement efficiency")
        val WATER_MOVEMENT_EFFICIENCY: SelectionAttribute = MovementAttribute("Water movement efficiency")
        val AIR_DRAG_MODIFIER: SelectionAttribute = MovementAttribute("Air drag modifier")
        val BOUNCINESS: SelectionAttribute = MovementAttribute("Bounciness")
        val FRICTION_MODIFIER: SelectionAttribute = MovementAttribute("Friction modifier")

        val GRAVITY: SelectionAttribute = FallingAttribute("Gravity")
        val SAFE_FALL_DISTANCE: SelectionAttribute = FallingAttribute("Safe fall distance")
        val FALL_DAMAGE_MULTIPLIER: SelectionAttribute = FallingAttribute("Fall damage multiplier")
    }
}

internal class HealthAttribute(val name: String) : Attribute, SelectionAttribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_HealthAttribute_ttsn(this.name, "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_HealthAttribute_ttsn(this.name, "Direct", value)
        entity.deselect()
    }
}

internal class CombatAttribute(val name: String) : Attribute, SelectionAttribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_CombatAttribute_ttsn(this.name, "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_CombatAttribute_ttsn(this.name, "Direct", value)
        entity.deselect()
    }
}

internal class KnockbackAttribute(val name: String) : Attribute, SelectionAttribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_KBAttribute_ttsn(this.name, "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_KBAttribute_ttsn(this.name, "Direct", value)
        entity.deselect()
    }
}

internal class MovementAttribute(val name: String) : Attribute, SelectionAttribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_MovementAttribute_ttsn(this.name, "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_MovementAttribute_ttsn(this.name, "Direct", value)
        entity.deselect()
    }
}

internal class FallingAttribute(val name: String) : Attribute, SelectionAttribute {
    override fun applyToPlayer(player: Player, value: Double) {
        player.select()
        PLAYER_ACTION_FallingAttribute_ttsn(this.name, "Direct", value)
        player.deselect()
    }

    override fun applyToEntity(entity: Entity, value: Double) {
        entity.select()
        ENTITY_ACTION_FallingAttribute_ttsn(this.name, "Direct", value)
        entity.deselect()
    }
}