package com.example.serialization._1_basics._5_iterables

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
class Project(val name: String)

fun main() {
    val json = Json { prettyPrint = true }
    val list = listOf(
        Project("kotlinx.serialization"),
        Project("kotlinx.coroutines")
    )
    val map = mapOf(
        "kotlinx.serialization" to Project("kotlinx.serialization"),
        "kotlinx.coroutines" to Project("kotlinx.coroutines")
        )
    println(json.encodeToString(map))
    println()
    println(json.encodeToString(list))

}