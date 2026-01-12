package dev.nektom.serial.core

sealed class SerialNode

data class SerialObject(
    val members: Map<String, SerialNode>
) : Map<String, SerialNode> by members, SerialNode()

@Suppress("JavaDefaultMethodsNotOverriddenByDelegation")
data class SerialArray(
    val items: List<SerialNode>
): SerialNode(), List<SerialNode> by items

data object SerialNull : SerialNode()

sealed class SerialPrimitive : SerialNode()

data class SerialNumber(val number: Number) : SerialPrimitive()

data class SerialString(val string: String) : SerialPrimitive()
