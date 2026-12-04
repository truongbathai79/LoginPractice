package com.example.loginpractice

/**
 * Logic xác thực mẫu để phục vụ bài thực hành và unit test.
 * Không dùng tài khoản/mật khẩu hard-code cho ứng dụng thực tế.
 */
class LoginValidator {

    fun validate(username: String, password: String): LoginResult {
        if (username.isBlank()) return LoginResult.EmptyUsername
        if (password.isBlank()) return LoginResult.EmptyPassword

        val validAccount =
            (username == "admin" && password == "123456") ||
            (username == "student" && password == "123456")

        return if (validAccount) {
            LoginResult.Success
        } else {
            LoginResult.InvalidCredentials
        }
    }
}

enum class LoginResult {
    EmptyUsername,
    EmptyPassword,
    Success,
    InvalidCredentials
}
