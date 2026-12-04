package com.example.loginpractice

import org.junit.Assert.assertEquals
import org.junit.Test

class LoginValidatorTest {

    private val validator = LoginValidator()

    @Test
    fun adminAccountIsAccepted() {
        assertEquals(
            LoginResult.Success,
            validator.validate("admin", "123456")
        )
    }

    @Test
    fun studentAccountIsAccepted() {
        assertEquals(
            LoginResult.Success,
            validator.validate("student", "123456")
        )
    }

    @Test
    fun wrongPasswordIsRejected() {
        assertEquals(
            LoginResult.InvalidCredentials,
            validator.validate("admin", "111111")
        )
    }

    @Test
    fun emptyUsernameIsRejected() {
        assertEquals(
            LoginResult.EmptyUsername,
            validator.validate("", "123456")
        )
    }

    @Test
    fun emptyPasswordIsRejected() {
        assertEquals(
            LoginResult.EmptyPassword,
            validator.validate("admin", "")
        )
    }
}
