package com.example.serialization.advanced.polymorphic.module

import kotlinx.serialization.Serializable

abstract class BaseRequest()
@Serializable
data class RequestA(val id: Int): BaseRequest()
@Serializable
data class RequestB(val s: String): BaseRequest()
