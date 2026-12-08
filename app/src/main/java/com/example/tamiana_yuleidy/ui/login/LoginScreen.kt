package com.example.tamiana_yuleidy.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tamiana_yuleidy.R
import com.example.tamiana_yuleidy.data.model.Volunteer
import com.example.tamiana_yuleidy.domain.model.AuthenticationError
import com.example.tamiana_yuleidy.ui.AppViewModelProvider
import com.example.tamiana_yuleidy.ui.common.InventoryTopAppBar
import com.example.tamiana_yuleidy.ui.common.messageRes

/** Conecta la pantalla de login con su ViewModel y avisa cuando el usuario ya entró. */
@Composable
fun LoginScreen(
    onLoginSuccess: (Volunteer) -> Unit,
    viewModel: LoginViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val uiState = viewModel.uiState

    // Cuando el login sale bien se va al menú una sola vez.
    LaunchedEffect(uiState.authenticatedVolunteer) {
        uiState.authenticatedVolunteer?.let { volunteer ->
            onLoginSuccess(volunteer)
            viewModel.onNavigationHandled()
        }
    }

    LoginContent(
        uiState = uiState,
        onUsernameChange = viewModel::onUsernameChange,
        onPasswordChange = viewModel::onPasswordChange,
        onPasswordVisibilityToggle = viewModel::onPasswordVisibilityToggle,
        onLoginClick = viewModel::onLoginClick,
    )
}

/** Dibuja el login. No guarda nada, solo muestra el estado y avisa lo que toca el usuario. */
@Composable
fun LoginContent(
    uiState: LoginUiState,
    onUsernameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onPasswordVisibilityToggle: () -> Unit,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { InventoryTopAppBar(title = stringResource(R.string.login_title), canNavigateBack = false) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = stringResource(R.string.foundation_name))

            OutlinedTextField(
                value = uiState.username,
                onValueChange = onUsernameChange,
                label = { Text(stringResource(R.string.login_username_label)) },
                isError = uiState.error == AuthenticationError.USERNAME_REQUIRED,
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = uiState.password,
                onValueChange = onPasswordChange,
                label = { Text(stringResource(R.string.login_password_label)) },
                isError = uiState.error == AuthenticationError.PASSWORD_REQUIRED ||
                    uiState.error == AuthenticationError.INVALID_CREDENTIALS,
                singleLine = true,
                visualTransformation = if (uiState.isPasswordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                modifier = Modifier.fillMaxWidth(),
            )

            // Se usa un botón con texto para que se entienda qué hace sin ver un ícono.
            TextButton(onClick = onPasswordVisibilityToggle, shape = RectangleShape) {
                Text(
                    stringResource(
                        if (uiState.isPasswordVisible) R.string.login_hide_password else R.string.login_show_password,
                    ),
                )
            }

            // TalkBack lee el error apenas aparece.
            uiState.error?.let { error ->
                Text(
                    text = stringResource(error.messageRes()),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                )
            }

            Button(
                onClick = onLoginClick,
                enabled = !uiState.isLoading,
                shape = RectangleShape,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    stringResource(if (uiState.isLoading) R.string.login_in_progress else R.string.login_button),
                )
            }

            Text(text = stringResource(R.string.login_test_account_admin))
            Text(text = stringResource(R.string.login_test_account_volunteer))
        }
    }
}
