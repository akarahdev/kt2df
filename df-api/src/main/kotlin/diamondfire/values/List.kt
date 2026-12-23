package diamondfire.values

import diamondfire.intrinsics.annotations.PassThisByRef
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl

fun <T> createList(): DfList<T> {
    val list: DfList<T> = gval("Current Health", "Default")
    SET_VARIABLE_CreateList_sv(list)
    return list
}

abstract class DfList<T> {
    @PassThisByRef
    fun append(elem: T) {
        SET_VARIABLE_AppendValue_svp1(this, elem)
    }

    @PassThisByRef
    fun get(index: Int): T? {
        val len: Int = gval("Current Health", "Default")
        SET_VARIABLE_ListLength_svsl(len, this)

        if(index > len) {
            return null
        }

        val out: T = gval("Current Health", "Default")
        SET_VARIABLE_GetListValue_svslsn(out, this, index)
        return out
    }

    @PassThisByRef
    fun length(): Int {
        val len: Int = gval("Current Health", "Default")
        SET_VARIABLE_ListLength_svsl(len, this)
        return len
    }
}

