package diamondfire.collections

import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.BRACKET_Close_Norm
import diamondfire.intrinsics.codeblocks.BRACKET_Open_Norm
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKey_sdst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDict_svslsl
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDictValue_svsdst
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetDictValue_svstsa
import diamondfire.intrinsics.codeblocks.phantom

fun <K: String, V> dictOf(): Dictionary<K, V> {
    val list: Dictionary<K, V> = phantom()
    SET_VARIABLE_CreateDict_svslsl(list)
    return list
}

abstract class Dictionary<K: String, V> {
    operator fun set(key: K, value: V) {
        SET_VARIABLE_SetDictValue_svstsa(this, key, value)
    }

    operator fun get(key: K): V? {
        IF_VARIABLE_DictHasKey_sdst(this, key)
        BRACKET_Open_Norm()
        if(true) {
            val out: V? = phantom()
            SET_VARIABLE_GetDictValue_svsdst(out, this, key)
            return out
        }
        BRACKET_Close_Norm()
        return null
    }
}

