package dev.akarah.kt2df.compiler

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.CodeTemplate
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BlockTag
import dev.akarah.kt2df.compiler.compiler.LogGenerationVisitor
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
import org.jetbrains.kotlin.ir.util.dump
import org.jetbrains.kotlin.ir.visitors.acceptVoid
import java.io.File

class IrDumpExtension : IrGenerationExtension {
    override fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    ) {
        val lv = LogGenerationVisitor()
        moduleFragment.acceptVoid(lv)
        lv.writeLog()

        File("./blah.txt").writeText(
            CodeTemplate(
                "Endistic",
                "h",
                1,
                CodeData(listOf(
                    PlayerEvent("Join"),
                    PlayerAction(
                        "SendMessage",
                        Args.create()
                            .singleton("0", BlockTag("Inherit Styles", "True"))
                            .singleton("1", BlockTag("Text Value Merging", "No spaces"))
                            .singleton("2", BlockTag("Alignment Mode", "Regular"))
                    )
                ))
            ).codeJson().toString()
        )
    }
}