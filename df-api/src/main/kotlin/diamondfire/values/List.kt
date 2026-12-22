package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport

@NoExport
external fun <T> dfList(): DfList<T>

@NoExport
abstract class DfList<T> {
    fun appended(elem: T): DfList<T> {
        intrinsicImplementation()
    }
}

