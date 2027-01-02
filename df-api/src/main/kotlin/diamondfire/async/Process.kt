package diamondfire.async

import diamondfire.intrinsics.codeblocks.BRACKET_Close_Norm
import diamondfire.intrinsics.codeblocks.BRACKET_Open_Norm
import diamondfire.intrinsics.codeblocks.CONTROL_Return_
import diamondfire.intrinsics.codeblocks.CONTROL_Wait_tsn
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_VarExists_sv
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap1
import diamondfire.intrinsics.codeblocks.IF_VARIABLE_noteq_sap1
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa
import diamondfire.intrinsics.codeblocks.gameVar

class Process<T>(val func: () -> T) : Future<T> {
    companion object {
        var ID_COUNTER: Int = 0
    }

    val id: String = "process.future.${++ID_COUNTER}"

    override fun start() {
        runAsProcess(id) {
            return@runAsProcess this.func()
        }
    }

    override fun await(): T {
        while(true) {
            IF_VARIABLE_VarExists_sv(gameVar(id))
            BRACKET_Open_Norm()
            if(true) {
                return gameVar(id)
            }
            BRACKET_Close_Norm()
            CONTROL_Wait_tsn("Ticks", 1)
        }
    }

}