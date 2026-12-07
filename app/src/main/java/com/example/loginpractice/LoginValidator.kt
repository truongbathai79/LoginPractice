package com.example.loginpractice

enum class LoginResult {
    SUCCESS,
    EMPTY_USERNAME,
    EMPTY_PASSWORD,
    INVALID_CREDENTIALS
}

object LoginValidator {
    private const val VALID_USERNAME = "admin"
    private const val VALID_PASSWORD = "123456"

    fun validate(username: String, password: String): LoginResult {
        if (username.isBlank()) return LoginResult.EMPTY_USERNAME
        if (password.isBlank()) return LoginResult.EMPTY_PASSWORD

        return if (username == VALID_USERNAME && password == VALID_PASSWORD) {
            LoginResult.SUCCESS
        } else {
            LoginResult.INVALID_CREDENTIALS
        }
    }
}
