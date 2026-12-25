package diamondfire.values

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl
import diamondfire.intrinsics.codeblocks.phantom

fun <T> createList(): DfList<T> {
    val list: DfList<T> = phantom()
    SET_VARIABLE_CreateList_sv(list)
    return list
}

abstract class DfList<T> {
    fun append(elem: T) {
        SET_VARIABLE_AppendValue_svp1(this, elem)
    }

    fun get(index: Int): T? {
        val len: Int = phantom()
        SET_VARIABLE_ListLength_svsl(len, this)

        if(index > len) {
            return null
        }

        val out: T = phantom()
        SET_VARIABLE_GetListValue_svslsn(out, this, index)
        return out
    }

    fun length(): Int {
        val len: Int = phantom()
        SET_VARIABLE_ListLength_svsl(len, this)
        return len
    }
}

