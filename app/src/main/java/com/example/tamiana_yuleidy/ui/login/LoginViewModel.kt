package com.example.tamiana_yuleidy.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tamiana_yuleidy.domain.model.AuthenticationResult
import com.example.tamiana_yuleidy.domain.usecase.AuthenticateVolunteerUseCase
import kotlinx.coroutines.launch

/** Guarda lo que escribe el usuario en el login y responde a sus acciones. */
class LoginViewModel(
    private val authenticateVolunteer: AuthenticateVolunteerUseCase,
) : ViewModel() {

    // Se usa mutableStateOf porque los campos de texto deben actualizarse al instante.
    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onUsernameChange(username: String) {
        uiState = uiState.copy(username = username, error = null)
    }

    fun onPasswordChange(password: String) {
        uiState = uiState.copy(password = password, error = null)
    }

    fun onPasswordVisibilityToggle() {
        uiState = uiState.copy(isPasswordVisible = !uiState.isPasswordVisible)
    }

    fun onLoginClick() {
        // Evita que se mande dos veces si la persona toca el botón muy rápido.
        if (uiState.isLoading) return
        uiState = uiState.copy(isLoading = true, error = null)
        viewModelScope.launch {
            uiState = when (val result = authenticateVolunteer(uiState.username, uiState.password)) {
                is AuthenticationResult.Success -> uiState.copy(
                    isLoading = false,
                    password = "",
                    authenticatedVolunteer = result.volunteer,
                )
                is AuthenticationResult.Failure -> uiState.copy(isLoading = false, error = result.error)
            }
        }
    }

    /** La pantalla llama a esto después de ir al menú para no hacerlo dos veces. */
    fun onNavigationHandled() {
        uiState = uiState.copy(authenticatedVolunteer = null)
    }
}
