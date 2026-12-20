package diamondfire.values

class Player(val uuid: String) {
    fun sendMessage(text: Text) {
        return diamondfire.playeraction.sendMessage(dftextconv(text))
    }

    fun teleport(location: Location) {
        return diamondfire.playeraction.teleport(dflocconv(location))
    }
}