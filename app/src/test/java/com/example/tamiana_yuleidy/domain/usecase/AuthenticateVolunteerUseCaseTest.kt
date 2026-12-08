package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.repository.DefaultAuthRepository
import com.example.tamiana_yuleidy.data.source.VolunteerInMemoryDataSource
import com.example.tamiana_yuleidy.domain.model.AuthenticationError
import com.example.tamiana_yuleidy.domain.model.AuthenticationResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Prueba el login con datos correctos, con campos vacíos y con una contraseña equivocada. */
class AuthenticateVolunteerUseCaseTest {

    private val authenticateVolunteer =
        AuthenticateVolunteerUseCase(DefaultAuthRepository(VolunteerInMemoryDataSource()))

    @Test
    fun correctCredentials_succeed() = runBlocking {
        val result = authenticateVolunteer("  voluntario ", "familia2026")
        assertTrue(result is AuthenticationResult.Success)
    }

    @Test
    fun emptyUsername_fails() = runBlocking {
        assertEquals(
            AuthenticationResult.Failure(AuthenticationError.USERNAME_REQUIRED),
            authenticateVolunteer("", "familia2026"),
        )
    }

    @Test
    fun emptyPassword_fails() = runBlocking {
        assertEquals(
            AuthenticationResult.Failure(AuthenticationError.PASSWORD_REQUIRED),
            authenticateVolunteer("voluntario", ""),
        )
    }

    @Test
    fun wrongPassword_fails() = runBlocking {
        assertEquals(
            AuthenticationResult.Failure(AuthenticationError.INVALID_CREDENTIALS),
            authenticateVolunteer("voluntario", "Familia2026"),
        )
    }
}
