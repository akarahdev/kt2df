package diamondfire.collections

import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_svp1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_svp2p2
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetListValue_svsnsa
import diamondfire.intrinsics.codeblocks.phantom

fun <T> listOf(): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_sv(dfList)
    return dfList
}

fun <T> listOf(v1: T): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_svp1(dfList, v1)
    return dfList
}

fun <T> listOf(v1: T, v2: T): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_svp2p2(dfList, v1, v2)
    return dfList
}

fun <T> listOf(v1: T, v2: T, v3: T): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_svp2p2(dfList, v1, v2)
    SET_VARIABLE_AppendValue_svp1(dfList, v3)
    return dfList
}

fun <T> listOf(v1: T, v2: T, v3: T, v4: T): List<T> {
    val dfList: List<T> = phantom()
    SET_VARIABLE_CreateList_svp2p2(dfList, v1, v2)
    SET_VARIABLE_AppendValue_svp2p2(dfList, v3, v4)
    return dfList
}

abstract class List<T> {
    fun append(elem: T): List<T> {
        val out = this
        SET_VARIABLE_AppendValue_svp1(out, elem)
        return out
    }

    fun set(idx: Int, elem: T): List<T> {
        val out = this
        SET_VARIABLE_SetListValue_svsnsa(out, idx, elem)
        return out
    }

    operator fun get(index: Int): T? {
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

    fun <U> map(func: (T) -> U): List<U> {
        var outList = listOf<U>()
        for(elem in this) {
            outList = outList.append(func(elem))
        }
        return outList
    }

    operator fun iterator(): Iterator<T> {
        return ListIterator(this)
    }
}

internal class ListIterator<T>(val list: List<T>, var idx: Int = 1) : Iterator<T> {
    override fun next(): T {
        val elem = list.get(idx)!!
        idx++
        return elem
    }

    override fun hasNext(): Boolean {
        return idx <= this.list.length()
    }
}