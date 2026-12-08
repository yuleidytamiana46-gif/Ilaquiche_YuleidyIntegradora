package com.example.tamiana_yuleidy.ui.login

import com.example.tamiana_yuleidy.data.model.Volunteer
import com.example.tamiana_yuleidy.domain.model.AuthenticationError

/**
 * Todo lo que muestra la pantalla de login.
 * Cuando authenticatedVolunteer tiene un valor, la pantalla sabe que debe ir al menú.
 */
data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: AuthenticationError? = null,
    val authenticatedVolunteer: Volunteer? = null,
)
