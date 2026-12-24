package diamondfire.values

class EquipmentSlot private constructor(val id: String){
    companion object {
        val ANY = EquipmentSlot("Any")
        val MAIN_HAND = EquipmentSlot("Main hand")
        val OFF_HAND = EquipmentSlot("Off hand")
    }
}

