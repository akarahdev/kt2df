package dev.akarah.kt2df.compiler.extension

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent

object ExtensionCodeStorage {
    val templates: MutableList<CodeData> = mutableListOf()

    val eventFunctions: MutableMap<String, MutableList<String>> = mutableMapOf<String, MutableList<String>>().withDefault { mutableListOf() }

    val eventTypeMap = mapOf(
        "diamondfire.events.game.PlotStartupEvent" to GameEvent("PlotStartup"),
        "diamondfire.events.player.PlayerJoinEvent" to PlayerEvent("Join"),
        "diamondfire.events.player.PlayerCommandEvent" to PlayerEvent("Command")
    )
}