package com.example.serialization.advanced.polymorphic.module

import kotlinx.serialization.Serializable

abstract class BaseResponse()
@Serializable
data class ResponseC(val payload: Long): BaseResponse()
@Serializable
data class ResponseD(val payload: ByteArray): BaseResponse()
