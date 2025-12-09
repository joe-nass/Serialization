package com.example.serialization.basics._6_nothing

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable // Do we need the annotation?
sealed class ParametrizedParent<out R> {
    @Serializable
    data class ChildWithoutParameter(val value: Int) : ParametrizedParent<Nothing>()
}

//@Serializable
//class Example(val x : ParametrizedParent<Nothing>)

fun main() {
    println(Json.encodeToString(ParametrizedParent.ChildWithoutParameter(42)))
//    println(Json.encodeToString(Example(ParametrizedParent.ChildWithoutParameter(42))))
}