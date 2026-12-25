package diamondfire.values

import diamondfire.intrinsicImplementation
import diamondfire.intrinsics.annotations.NoExport
import diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvp1
import diamondfire.intrinsics.codeblocks.phantom

fun Text(input: Any): Text {
    val out: Text = phantom()
    SET_VARIABLE_StyledText_ttsvp1("No spaces", "True", out, input)
    return out
}

@NoExport
abstract class Text {

}

