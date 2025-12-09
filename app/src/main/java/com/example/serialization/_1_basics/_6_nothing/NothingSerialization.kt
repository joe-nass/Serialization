package com.example.serialization._1_basics._6_nothing

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

//@Serializable // Do we need the annotation?
sealed class ParametrizedParent<out R> {
    @Serializable
    data class ChildWithoutParameter(val value: Int) : ParametrizedParent<Nothing>()
}
/*
@Serializable
data class Example(val parent: ParametrizedParent<Int>)
*/

fun main() {
    println(Json.encodeToString(ParametrizedParent.ChildWithoutParameter(42)))
}