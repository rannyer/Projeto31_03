package com.example.projeto31_03.data

import kotlinx.coroutines.delay

class AuthReposiory {
    suspend fun login(username: String, password: String): Result<String> {

        delay(3000)
        return if (username == "user" && password == "password") {
            Result.success("token_abc_123_456")
        } else {
            Result.failure(Exception("Credenciais inválidas"))
        }
    }
}