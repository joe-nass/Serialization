package com.example.serialization.advanced.polymorphic.module

import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class Message(
    @Polymorphic val request: BaseRequest,
    @Polymorphic val response: BaseResponse
)