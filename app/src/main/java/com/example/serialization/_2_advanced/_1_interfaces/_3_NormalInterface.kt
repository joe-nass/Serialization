package com.example.serialization._2_advanced._1_interfaces

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

interface Animal {
    val name: String
}

@Serializable
@SerialName("dog")
data class Dog(override val name: String, val breed: String) : Animal

@Serializable
@SerialName("cat")
data class Cat(override val name: String, val lives: Int) : Animal

@Serializable
data class Farm(
    val resident: Animal
)

fun main() {
    // We MUST define the module.
    // The annotation on 'Animal' enables polymorphism, but it doesn't know 'Dog' exists.
    val animalModule = SerializersModule {
        polymorphic(Animal::class) {
            subclass(Dog::class)
            subclass(Cat::class)
        }
    }

    // Pass the module to Json
    val json = Json {
        serializersModule = animalModule
        prettyPrint = true
    }
    val myFarm = Farm(resident = Dog("Rex", "German Shepherd"))
    val interfaceResult = json.encodeToString(myFarm)
    println(interfaceResult)

    // Verification: Decode it back
    val decodedZoo = json.decodeFromString<Farm>(interfaceResult)
    println("Decoded animal is a Dog? ${decodedZoo.resident is Dog}")
}