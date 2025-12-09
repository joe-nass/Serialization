package com.example.serialization._1_basics._2_generic

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
class Box<T>(val contents: T)

@Serializable
class User(val name: String)

@Serializable
class Project(val name: String,@SerialName("named owner") val owner: User)

@Serializable
class Data(
    val a: Box<Int>,
    val b: Box<Project>
)



fun main() {
    val data = Data(
        Box(42),
        Box(Project("kotlinx.serialization", User("Kotlin")))
    )

    println(Json.encodeToString(data))
}