package dev.akarah.kt2df.compiler.compiler.codegen

import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import kotlin.to

object EventData {
    val eventTypeMap = mapOf<String, TemplateElement>(
        "diamondfire.events.game.PlotStartupEvent" to GameEvent("PlotStartupEvent"),
        "diamondfire.events.player.PlayerJoinEvent" to PlayerEvent("Join"),
        "diamondfire.events.player.PlayerCommandEvent" to PlayerEvent("Command")
    )
}