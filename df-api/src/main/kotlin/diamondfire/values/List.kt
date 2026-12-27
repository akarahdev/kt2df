package diamondfire.values

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl
import diamondfire.intrinsics.codeblocks.phantom

fun <T> listOf(): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_sv(dfList)
    return dfList
}

abstract class List<T> {
    fun append(elem: T): List<T> {
        val out = this
        SET_VARIABLE_AppendValue_svp1(out, elem)
        return out
    }

    fun get(index: Int): T? {
        val len: Int = this.length()

        if(index > len) {
            return null
        }

        if(index <= 0) {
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

