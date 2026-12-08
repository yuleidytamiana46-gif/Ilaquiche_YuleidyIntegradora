package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.repository.AuthRepository
import com.example.tamiana_yuleidy.domain.model.AuthenticationError
import com.example.tamiana_yuleidy.domain.model.AuthenticationResult

/** Revisa el usuario y la contraseña y dice si el voluntario puede entrar. */
class AuthenticateVolunteerUseCase(
    private val authRepository: AuthRepository,
) {

    suspend operator fun invoke(username: String, password: String): AuthenticationResult {
        val trimmedUsername = username.trim()
        // Si falta algún dato no tiene sentido buscar la cuenta.
        if (trimmedUsername.isEmpty()) {
            return AuthenticationResult.Failure(AuthenticationError.USERNAME_REQUIRED)
        }
        if (password.isEmpty()) {
            return AuthenticationResult.Failure(AuthenticationError.PASSWORD_REQUIRED)
        }
        val volunteer = authRepository.authenticate(trimmedUsername, password)
            ?: return AuthenticationResult.Failure(AuthenticationError.INVALID_CREDENTIALS)
        return AuthenticationResult.Success(volunteer)
    }
}
