package com.example.loginpractice

import org.junit.Assert.assertEquals
import org.junit.Test

class LoginValidatorTest {

    @Test
    fun validCredentials_returnSuccess() {
        assertEquals(
            LoginResult.SUCCESS,
            LoginValidator.validate("admin", "1234561")
        )
    }

    @Test
    fun wrongPassword_returnInvalidCredentials() {
        assertEquals(
            LoginResult.INVALID_CREDENTIALS,
            LoginValidator.validate("admin", "wrong")
        )
    }

    @Test
    fun emptyUsername_returnEmptyUsername() {
        assertEquals(
            LoginResult.EMPTY_USERNAME,
            LoginValidator.validate("", "123456")
        )
    }

    @Test
    fun emptyPassword_returnEmptyPassword() {
        assertEquals(
            LoginResult.EMPTY_PASSWORD,
            LoginValidator.validate("admin", "")
        )
    }

    @Test
    fun wrongUsername_returnInvalidCredentials() {
        assertEquals(
            LoginResult.INVALID_CREDENTIALS,
            LoginValidator.validate("student", "123456")
        )
    }
}
