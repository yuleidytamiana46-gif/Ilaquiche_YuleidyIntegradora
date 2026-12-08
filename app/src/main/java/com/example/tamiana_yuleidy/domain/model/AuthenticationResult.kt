package com.example.tamiana_yuleidy.domain.model

import com.example.tamiana_yuleidy.data.model.Volunteer

/** Lo que pasa al intentar entrar: se pudo entrar o hubo un error. */
sealed interface AuthenticationResult {

    data class Success(val volunteer: Volunteer) : AuthenticationResult

    data class Failure(val error: AuthenticationError) : AuthenticationResult
}

/** Razones por las que no se pudo entrar a la app. */
enum class AuthenticationError {
    USERNAME_REQUIRED,
    PASSWORD_REQUIRED,
    INVALID_CREDENTIALS,
}
