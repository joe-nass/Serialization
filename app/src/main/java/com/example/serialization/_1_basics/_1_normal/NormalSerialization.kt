package com.example.serialization._1_basics._1_normal

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
class Project(val name: String, val owner: User, val maintainer: User)

@Serializable
class User(val name: String)

fun main() {
    val owner = User("kotlin")
    val data = Project("kotlinx.serialization", owner, owner)
    println(Json.encodeToString(data))
}