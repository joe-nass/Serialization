package com.example.serialization._1_basics._7_sealed_interface

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
sealed interface ErrorState

@Serializable
data class NetworkError(val code: Int) : ErrorState

@Serializable
data class AuthError(val user: String) : ErrorState

fun main() {
    val json = Json { prettyPrint = true }
    val errors: List<ErrorState> = listOf(
        NetworkError(503),
        AuthError("admin_user")
    )
    println(json.encodeToString(errors))
}