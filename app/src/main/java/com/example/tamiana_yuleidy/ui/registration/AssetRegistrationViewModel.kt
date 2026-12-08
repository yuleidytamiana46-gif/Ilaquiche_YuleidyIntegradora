package com.example.tamiana_yuleidy.ui.registration

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition
import com.example.tamiana_yuleidy.domain.model.RegisterAssetResult
import com.example.tamiana_yuleidy.domain.usecase.RegisterAssetUseCase
import kotlinx.coroutines.launch

/** Guarda lo que se escribe en el formulario de registro y responde a los botones. */
class AssetRegistrationViewModel(
    private val registerAsset: RegisterAssetUseCase,
) : ViewModel() {

    // Se usa mutableStateOf porque los campos de texto deben actualizarse al instante.
    var uiState by mutableStateOf(AssetRegistrationUiState())
        private set

    // Cada vez que el usuario cambia un campo se borra el error que tenía ese campo.

    fun onNameChange(name: String) {
        uiState = uiState.copy(
            formInput = uiState.formInput.copy(name = name),
            validation = uiState.validation.copy(nameError = null),
        )
    }

    fun onCategorySelected(category: AssetCategory) {
        uiState = uiState.copy(
            formInput = uiState.formInput.copy(category = category),
            validation = uiState.validation.copy(categoryError = null),
        )
    }

    fun onQuantityChange(quantityText: String) {
        uiState = uiState.copy(
            formInput = uiState.formInput.copy(quantityText = quantityText),
            validation = uiState.validation.copy(quantityError = null),
        )
    }

    fun onConditionSelected(condition: AssetCondition) {
        uiState = uiState.copy(
            formInput = uiState.formInput.copy(condition = condition),
            validation = uiState.validation.copy(conditionError = null),
        )
    }

    fun onDonorNameChange(donorName: String) {
        uiState = uiState.copy(
            formInput = uiState.formInput.copy(donorName = donorName),
            validation = uiState.validation.copy(donorNameError = null),
        )
    }

    /** Intenta guardar. Si sale bien deja el formulario vacío para registrar el siguiente bien. */
    fun onSaveClick() {
        if (uiState.isSaving) return
        uiState = uiState.copy(isSaving = true)
        viewModelScope.launch {
            uiState = when (val result = registerAsset(uiState.formInput)) {
                is RegisterAssetResult.Success -> AssetRegistrationUiState(
                    lastRegisteredAssetName = result.registeredAsset.name,
                )
                is RegisterAssetResult.InvalidForm -> uiState.copy(
                    isSaving = false,
                    validation = result.validation,
                )
            }
        }
    }

    fun onClearClick() {
        uiState = AssetRegistrationUiState()
    }

    /** La pantalla llama a esto después de mostrar el aviso para no repetirlo. */
    fun onSuccessMessageShown() {
        uiState = uiState.copy(lastRegisteredAssetName = null)
    }
}
