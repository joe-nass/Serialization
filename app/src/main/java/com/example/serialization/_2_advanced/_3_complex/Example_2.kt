package com.example.serialization._2_advanced._3_complex

import kotlinx.serialization.Contextual
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import java.util.Date

@Serializable
data class Event(
    val name: String,
    @Contextual val time: Date
)

// Serializer A: Epoch Milliseconds (Long)
object DateLongSerializer : KSerializer<Date> {
    override val descriptor = PrimitiveSerialDescriptor("Date", PrimitiveKind.LONG)
    override fun serialize(encoder: Encoder, value: Date) = encoder.encodeLong(value.time)
    override fun deserialize(decoder: Decoder) = Date(decoder.decodeLong())
}

// Serializer B: String
object DateStringSerializer : KSerializer<Date> {
    override val descriptor = PrimitiveSerialDescriptor("Date", PrimitiveKind.STRING)
    override fun serialize(encoder: Encoder, value: Date) = encoder.encodeString(value.toString())
    override fun deserialize(decoder: Decoder) = Date()
}

fun main() {
    val event = Event("Concert", Date())

    // Json 1: Internal Database (Compact Longs)
    val dbFormat = Json {
        serializersModule = SerializersModule {
            contextual(Date::class, DateLongSerializer)
        }
        prettyPrint = true
    }

    // Json 2: Public API (Readable Strings)
    val apiFormat = Json {
        serializersModule = SerializersModule {
            contextual(Date::class, DateStringSerializer)
        }
        prettyPrint = true
    }

    println("DB Format:  " + dbFormat.encodeToString(event))

    println("API Format: " + apiFormat.encodeToString(event))
}