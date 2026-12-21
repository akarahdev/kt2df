package diamondfire.codeblocks.playeraction

import diamondfire.values.Df
import diamondfire.values.Location
import diamondfire.values.Text

external fun sendMessage(value: Df<Text>)
external fun teleport(location: Df<Location>)