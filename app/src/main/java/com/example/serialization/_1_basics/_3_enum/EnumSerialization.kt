package com.example.serialization._1_basics._3_enum

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

enum class Status { SUPPORTED , @SerialName("named entry") Named}

@Serializable
class Project(val name: String, val status: Status)

fun main() {
    val data = Project("kotlinx.serialization", Status.SUPPORTED)
    val data2 = Project("kotlinx.serialization", Status.Named)
    println(Json.encodeToString(data))
    println(Json.encodeToString(data2))
}