package com.example.serialization._1_basics._4_pairs

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
class Project(val name: String)

fun main() {
    val pair = Pair(1, Project("kotlinx.serialization"))
    println(Json.encodeToString(pair))
}