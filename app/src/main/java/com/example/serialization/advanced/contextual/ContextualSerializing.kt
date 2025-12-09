package com.example.serialization.advanced.contextual

import kotlinx.serialization.Contextual
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule

// library cannot reach to modify
data class UserID(val id: String)

// our custom KSerializer
object UserIDSerializer : KSerializer<UserID> {
    override val descriptor = PrimitiveSerialDescriptor("UserID", PrimitiveKind.STRING)
    override fun serialize(encoder: Encoder, value: UserID) = encoder.encodeString(value.id)
    override fun deserialize(decoder: Decoder): UserID = UserID(decoder.decodeString())
}

@Serializable
data class UserProfile(
    val name: String,
    @Contextual val uid: UserID // means: "I'll tell you how to serialize this later"
)

val thirdPartyModule = SerializersModule {
    // "Hey, whenever you see a Contextual UserID, use UserIDSerializer"
    contextual(UserID::class, UserIDSerializer)
}

fun main() {
    val json = Json { serializersModule = thirdPartyModule }

    val profile = UserProfile("Hamada", UserID("1234"))
    println(json.encodeToString(profile))
}