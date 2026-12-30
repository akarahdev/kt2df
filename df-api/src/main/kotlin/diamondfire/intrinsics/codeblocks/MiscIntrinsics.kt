package diamondfire.intrinsics.codeblocks

import diamondfire.intrinsics.annotations.NoExport

@NoExport
external fun <T> phantom(): T

external fun BRACKET_Open_Norm()
external fun BRACKET_Close_Norm()
external fun BRACKET_Open_Repeat()
external fun BRACKET_Close_Repeat()

external fun <T> localVar(id: String): T
external fun <T> gameVar(id: String): T