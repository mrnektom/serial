package dev.nektom.serial.transform

import dev.nektom.serial.Logger
import org.jetbrains.kotlin.backend.common.IrElementTransformerVoidWithContext
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.ir.IrStatement
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.util.classId

class ElementTransformer(
    private val pluginContext: IrPluginContext,
    private val logger: Logger,
): IrElementTransformerVoidWithContext() {
    override fun visitClassNew(declaration: IrClass): IrStatement {
        logger.info("visitClassNew: $declaration")
        return super.visitClassNew(declaration)
    }


}