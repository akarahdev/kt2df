package diamondfire.values

import diamondfire.component.EntityComponent
import diamondfire.component.ItemComponent
import diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_p1
import diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_

class Entity(val name: String) : Selection {
    override fun teleport(loc: Location) {
        select()
        PLAYER_ACTION_Teleport_ttsl("False", "False", loc)
        deselect()
    }

    fun setAttribute(attribute: EntityAttribute, value: Double) {
        attribute.applyToEntity(this, value)
    }

    fun <T> set(component: EntityComponent<T>, value: T) {
        component.applyToEntity(this, value)
    }

    fun <T> get(component: EntityComponent<T>): T {
        return component.getFromEntity(this)
    }

    internal fun select() {
        SELECT_OBJECT_EntityUUID_p1(this.name)
    }

    internal fun deselect() {
        SELECT_OBJECT_Reset_()
    }
}