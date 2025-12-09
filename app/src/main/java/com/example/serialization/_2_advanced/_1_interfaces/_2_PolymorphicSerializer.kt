package com.example.serialization._2_advanced._1_interfaces

import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

// No @Serializable
interface Project {

    val name: String
}

@Serializable
@SerialName("owned")
class OwnedProject(override val name: String, val owner: String) : Project

val module = SerializersModule {
    polymorphic(Any::class) {
        subclass(OwnedProject::class)
    }
}

fun main() {
    val json = Json {
        serializersModule = module
        prettyPrint = true
    }
    val data: Project = OwnedProject("kotlinx.coroutines", "kotlin")
    println(
        json.encodeToString(
            PolymorphicSerializer(Any::class),
            data
        )
    ) // <--- We used PolymorphicSerializer
    // We treated data as "Any" class
}