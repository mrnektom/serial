package dev.nektom.serial

import org.jetbrains.kotlin.cli.common.messages.CompilerMessageSeverity
import org.jetbrains.kotlin.cli.common.messages.MessageCollector

class Logger(
    val enabled: Boolean,
    val messageCollector: MessageCollector
    ) {

    fun info(message: String) {
        messageCollector.report(CompilerMessageSeverity.INFO, message)
    }
}