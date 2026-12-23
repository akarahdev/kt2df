package diamondfire.values

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.annotations.PassParamsByRef
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl

@NoExport
fun <T> dfList(): DfList<T> {
    val list: DfList<T> = gval("Current Health", "Default")
    SET_VARIABLE_CreateList_sv(list)
    return list
}

abstract class DfList<T> {
    @PassParamsByRef
    fun append(elem: T) {
        SET_VARIABLE_AppendValue_svp1(this, elem)
    }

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

    fun length(): Int {
        val len: Int = gval("Current Health", "Default")
        SET_VARIABLE_ListLength_svsl(len, this)
        return len
    }
}

