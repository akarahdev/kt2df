package diamondfire.collections

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeVars_ttp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomNumber_tsvsnsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa
import diamondfire.intrinsics.codeblocks.gameVar

class Box<T> {
    companion object {
        fun <T> use(value: T, func: (Box<T>) -> Unit) {
            val box = Box(value)
            func(box)
            box.free()
        }
    }

    val id: String

    constructor(value: T) {
        val i: Int = 0
        SET_VARIABLE_RandomNumber_tsvsnsn("Whole number", i, 0, 1000000000000)
        this.id = "box.$i"

        this.set(value)
    }

    fun get(): T {
        return gameVar(id)
    }

    fun set(value: T) {
        SET_VARIABLE_eq_svsa(
            gameVar(id),
            value
        )
    }

    fun free() {
        SET_VARIABLE_PurgeVars_ttp1("Entire name", "False", this.id)
    }
}