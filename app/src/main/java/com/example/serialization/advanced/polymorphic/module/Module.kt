package com.example.serialization.advanced.polymorphic.module

import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

private val SPACE = "%%%%%%%%%%%%%%%%%%%%%"
val requestAndResponseModule = SerializersModule {
    polymorphic(BaseRequest::class) {
        subclass(RequestA::class)
        subclass(RequestB::class)
    }
    polymorphic(BaseResponse::class) {
        subclass(ResponseC::class)
        subclass(ResponseD::class)
    }
}

val jsonFormat = Json {
    serializersModule = requestAndResponseModule
    prettyPrint = true
}

fun main() {
    val message = Message(
        request = RequestA(42),
        response = ResponseC(123456789L)
    )

    val jsonString = jsonFormat.encodeToString(message)
    println("Serialized JSON:")
    println(jsonString)

    val decodedMessage = jsonFormat.decodeFromString<Message>(jsonString)
    println("$SPACE\nDeserialized Object:")
    println(decodedMessage)

    println("\nType Check:")
    println("Request is RequestA: ${decodedMessage.request is RequestA}")
    println("Response is ResponseC: ${decodedMessage.response is ResponseC}")
}