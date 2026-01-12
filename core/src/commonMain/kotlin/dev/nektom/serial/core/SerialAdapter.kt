package dev.nektom.serial.core


interface SerialAdapter<T> {
    fun serialize(encoder: Encoder, value: T)
    fun deserialize(serial: SerialNode): T
}


interface Encoder {
    fun encodeObject(block: ObjectEncoder.() -> Unit)
    fun encodeArray(block: ArrayEncoder.() -> Unit)

}

interface ObjectEncoder {
    fun encodeString(name: String, string: String)
    fun encodeInt(name: String, int: Int)
}

interface ArrayEncoder : Encoder {

}

class ListSerialAdapter<T>(private val adapter: SerialAdapter<T>) : SerialAdapter<List<T>> {
    override fun serialize(encoder: Encoder, value: List<T>) {
        encoder.encodeArray {
            for (item in value) {
                adapter.serialize(this, item)
            }
        }
    }

    override fun deserialize(serial: SerialNode): List<T> {
        val array = serial as SerialArray
        return array.map { adapter.deserialize(it) }
    }
}