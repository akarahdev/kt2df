package diamondfire.values

interface Selection {
    fun teleport(loc: Location) {
        diamondfire.codeblocks.playeraction.teleport(dflocconv(loc))
    }
}

class Player(val uuid: String) : Selection {
    fun sendMessage(text: Text) {
        diamondfire.codeblocks.playeraction.sendMessage(dftextconv(text))
    }

    override fun teleport(loc: Location) {
        diamondfire.codeblocks.playeraction.teleport(dflocconv(loc))
    }
}

class Entity(val uuid: String) : Selection {
    override fun teleport(loc: Location) {
        diamondfire.codeblocks.entityaction.teleport(dflocconv(loc))
    }
}