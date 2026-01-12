@file:OptIn(ExperimentalUuidApi::class, ExperimentalSerializationApi::class)

package dev.nektom.app

import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.cbor.cbor
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer
import kotlinx.serialization.cbor.ByteString
import kotlinx.serialization.cbor.Cbor
import kotlinx.serialization.cbor.Cbor.Default.decodeFromByteArray
import kotlinx.serialization.cbor.CborDecoder
import kotlinx.serialization.decodeFromByteArray
import kotlinx.serialization.encodeToByteArray
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.serializer
import tools.jackson.dataformat.cbor.CBORMapper
import java.util.UUID
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

fun main() = runBlocking {
    val httpClient = HttpClient {
        install(ContentNegotiation) {
            cbor(cbor)
        }
    }

//    val book = httpClient
//        .get("https://api.inkstory.net/v2/books/4fe5dc17-e2d0-417c-8224-034a7c6bdb44")
//        .body<Book>()
//
//    println(book)

    val book = Book(UUID.randomUUID())

    val encodedBook = CBORMapper.builder().build().writeValueAsBytes(book)

    val decodedBook = cbor.decodeFromByteArray<Book>(encodedBook)


    println(encodedBook)
    println(book)
    println(decodedBook)
}


@Serializable
data class Book(
    val id: @Serializable(UUIDSerializer::class) UUID
)

@Serializer(UUID::class)
class UUIDSerializer : KSerializer<UUID> {
    override fun serialize(encoder: Encoder, value: UUID) {
        encoder.encodeString(value.toString())
    }

    override fun deserialize(decoder: Decoder): UUID {
        val cborDecoder = decoder as CborDecoder

        val bytes = decoder.decodeSerializableValue(UUIDValue.serializer()).bytes.decodeToString()
        return UUID.fromString(bytes)
    }

    @Serializable
    @JvmInline
    value class UUIDValue(
        @ByteString
        val bytes: ByteArray
    )

}

val cbor = Cbor {
    ignoreUnknownKeys = true
    alwaysUseByteString = true
}