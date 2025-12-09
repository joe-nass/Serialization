package com.example.serialization.advanced.polymorphic.any

import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
class Data(
    @Polymorphic
    val project: Any
)

fun main() {
    val data = Data(OwnedProject("kotlinx.coroutines", "kotlin"))
    println(format.encodeToString(data))
}