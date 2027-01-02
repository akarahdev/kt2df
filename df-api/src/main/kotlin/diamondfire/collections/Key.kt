package diamondfire.collections

data class Key(val namespace: String, val key: String) {
    companion object {
        fun vanilla(key: String): Key {
            return Key("minecraft", key)
        }
    }

    override fun toString(): String {
        return "$namespace:$key"
    }
}