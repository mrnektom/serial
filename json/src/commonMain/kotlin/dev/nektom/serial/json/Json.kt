package dev.nektom.serial.json

import dev.nektom.serial.core.ArrayEncoder
import dev.nektom.serial.core.Encoder
import dev.nektom.serial.core.ObjectEncoder
import dev.nektom.serial.core.SerialAdapter
import dev.nektom.serial.core.SerialArray
import dev.nektom.serial.core.SerialNode
import dev.nektom.serial.core.SerialNull
import dev.nektom.serial.core.SerialNumber
import dev.nektom.serial.core.SerialObject
import dev.nektom.serial.core.SerialString


private val ObjectStart = "{ "
private val ObjectEnd = " }"
private val ObjectPairSeparator = ": "

class Json {
    fun <T> encodeAsString(value: T, adapter: SerialAdapter<T>): String {
        val builder = StringBuilder()
        val encoder = JsonEncoder(builder)
        adapter.serialize(encoder, value)
        return builder.toString()
    }
}

class JsonEncoder(val stringBuilder: StringBuilder) : Encoder {
    override fun encodeObject(block: ObjectEncoder.() -> Unit) {
        val objectEncoder = JsonObjectEncoder(stringBuilder)
        stringBuilder.append(ObjectStart)
        block(objectEncoder)
        if (stringBuilder.endsWith(", ")) stringBuilder.removeSuffix(", ")
        stringBuilder.append(ObjectEnd)
    }

    override fun encodeArray(block: ArrayEncoder.() -> Unit) {
        val arrayEncoder = JsonArrayEncoder(stringBuilder)
        stringBuilder.append("[ ")
        arrayEncoder.block()
        if (stringBuilder.endsWith(", ")) stringBuilder.removeSuffix(", ")
        stringBuilder.append(" ]")
    }
}

class JsonObjectEncoder(private val stringBuilder: StringBuilder) : ObjectEncoder {
    private var isEmpty = true
    override fun encodeString(name: String, string: String) {
        addCommaIfEmpty()
        stringBuilder.append("\"")
        stringBuilder.append(name)
        stringBuilder.append("\": \"")
        stringBuilder.append(string)
        stringBuilder.append("\"")
    }

    override fun encodeInt(name: String, int: Int) {
        addCommaIfEmpty()
        stringBuilder.append("\"")
        stringBuilder.append(name)
        stringBuilder.append("\": ")
        stringBuilder.append(int)
    }

    private fun addCommaIfEmpty() {
        if (!isEmpty) stringBuilder.append(", ")
        else isEmpty = false
    }
}

class JsonArrayEncoder(val stringBuilder: StringBuilder) : ArrayEncoder {
    private var isEmpty = true

    override fun encodeObject(block: ObjectEncoder.() -> Unit) {
        addCommaIfEmpty()
        val objectEncoder = JsonObjectEncoder(stringBuilder)
        stringBuilder.append(ObjectStart)
        block(objectEncoder)
        stringBuilder.append(ObjectEnd)
    }

    override fun encodeArray(block: ArrayEncoder.() -> Unit) {
        addCommaIfEmpty()
        val arrayEncoder = JsonArrayEncoder(stringBuilder)
        stringBuilder.append("[")
        arrayEncoder.block()
        stringBuilder.append("]")
    }


    private fun addCommaIfEmpty() {
        if (!isEmpty) stringBuilder.append(", ")
        else isEmpty = false
    }
}


private fun SerialNode.translateToString(): String {
    return when (this) {
        is SerialArray -> translateToString()
        SerialNull -> "null"
        is SerialObject -> translateToString()
        is SerialNumber -> translateToString()
        is SerialString -> translateToString()
    }
}

private fun SerialObject.translateToString(): String {
    return members.map { (key, value) ->
        buildString {
            append("\"$key\"")
            append(ObjectPairSeparator)
            append(value.translateToString())
        }
    }.joinToString(
        prefix = ObjectStart,
        postfix = ObjectEnd,
    )
}

private fun SerialArray.translateToString(): String {
    return items.joinToString(prefix = ObjectStart, postfix = ObjectEnd) {
        it.translateToString()
    }
}

private fun SerialNumber.translateToString(): String {
    return number.toString()
}

private fun SerialString.translateToString(): String {
    return "\"" + string + "\""
}