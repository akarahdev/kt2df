package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvp1

fun Text(input: Any): Text {
    val out: Text = gval("Name", "Default")
    SET_VARIABLE_StyledText_ttsvp1("No spaces", "True", out, input)
    return out
}

@NoExport
abstract class Text {

}

