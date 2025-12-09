package com.example.serialization._2_advanced._1_interfaces

import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

interface BaseRequest

@Serializable
data class RequestA(val id: Int) : BaseRequest

@Serializable
data class RequestB(val s: String) : BaseRequest

interface BaseResponse

@Serializable
data class ResponseC(val payload: Long) : BaseResponse

@Serializable
data class ResponseD(val payload: ByteArray) : BaseResponse

@Serializable
data class Message(
    @Polymorphic val request: BaseRequest,
    @Polymorphic val response: BaseResponse
)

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

fun main() {
    val json = Json {
        serializersModule = requestAndResponseModule
        prettyPrint = true
    }
    val message = Message(
        request = RequestA(42),
        response = ResponseC(123456789L)
    )
    val jsonString = json.encodeToString(message)
    println("Serialized JSON:")
    println(jsonString)
    val decodedMessage = json.decodeFromString<Message>(jsonString)
    println()
    println("Deserialized Object:")
    println(decodedMessage)

    println("Type Check:")
    println("Request is RequestA: ${decodedMessage.request is RequestA}")
    println("Response is ResponseC: ${decodedMessage.response is ResponseC}")
}