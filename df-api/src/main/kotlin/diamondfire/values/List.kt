package diamondfire.values

import diamondfire.intrinsicImplementation

external fun <T> dfList(): DfList<T>

abstract class DfList<T> {
    fun appended(elem: T): DfList<T> {
        intrinsicImplementation()
    }
}

