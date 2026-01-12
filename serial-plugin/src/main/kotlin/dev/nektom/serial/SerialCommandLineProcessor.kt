package dev.nektom.serial

import com.google.auto.service.AutoService
import org.jetbrains.kotlin.compiler.plugin.AbstractCliOption
import org.jetbrains.kotlin.compiler.plugin.CommandLineProcessor
import org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi

@OptIn(ExperimentalCompilerApi::class)
@AutoService(CommandLineProcessor::class)
class SerialCommandLineProcessor: CommandLineProcessor {
    override val pluginId = "serialPlugin"
    override val pluginOptions: Collection<AbstractCliOption> = listOf()
}