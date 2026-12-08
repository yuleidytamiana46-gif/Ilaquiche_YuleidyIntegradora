package com.example.tamiana_yuleidy.ui.registration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tamiana_yuleidy.R
import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition
import com.example.tamiana_yuleidy.domain.model.AssetFieldError
import com.example.tamiana_yuleidy.domain.usecase.ValidateAssetFormUseCase
import com.example.tamiana_yuleidy.ui.AppViewModelProvider
import com.example.tamiana_yuleidy.ui.common.InventoryTopAppBar
import com.example.tamiana_yuleidy.ui.common.ValidatedTextField
import com.example.tamiana_yuleidy.ui.common.labelRes
import com.example.tamiana_yuleidy.ui.common.toMessage

/** Conecta el formulario de registro con su ViewModel y muestra el aviso cuando se guarda un bien. */
@Composable
fun AssetRegistrationScreen(
    onNavigateUp: () -> Unit,
    viewModel: AssetRegistrationViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val successMessage = uiState.lastRegisteredAssetName?.let { assetName ->
        stringResource(R.string.registration_success_message, assetName)
    }

    LaunchedEffect(successMessage) {
        if (successMessage != null) {
            snackbarHostState.showSnackbar(successMessage)
            viewModel.onSuccessMessageShown()
        }
    }

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = stringResource(R.string.registration_title),
                canNavigateBack = true,
                onNavigateUp = onNavigateUp,
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        AssetRegistrationForm(
            uiState = uiState,
            onNameChange = viewModel::onNameChange,
            onCategorySelected = viewModel::onCategorySelected,
            onQuantityChange = viewModel::onQuantityChange,
            onConditionSelected = viewModel::onConditionSelected,
            onDonorNameChange = viewModel::onDonorNameChange,
            onSaveClick = viewModel::onSaveClick,
            onClearClick = viewModel::onClearClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

/** Dibuja el formulario. No guarda nada, solo muestra el estado y avisa lo que toca el usuario. */
@Composable
fun AssetRegistrationForm(
    uiState: AssetRegistrationUiState,
    onNameChange: (String) -> Unit,
    onCategorySelected: (AssetCategory) -> Unit,
    onQuantityChange: (String) -> Unit,
    onConditionSelected: (AssetCondition) -> Unit,
    onDonorNameChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val formInput = uiState.formInput
    val validation = uiState.validation

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(stringResource(R.string.registration_required_hint))

        ValidatedTextField(
            value = formInput.name,
            onValueChange = onNameChange,
            label = stringResource(R.string.registration_name_label),
            errorMessage = validation.nameError?.toMessage(),
            maxLength = ValidateAssetFormUseCase.NAME_MAX_LENGTH,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next,
            ),
        )

        AssetCategoryDropdown(
            selectedCategory = formInput.category,
            onCategorySelected = onCategorySelected,
            error = validation.categoryError,
        )

        ValidatedTextField(
            value = formInput.quantityText,
            onValueChange = onQuantityChange,
            label = stringResource(R.string.registration_quantity_label),
            errorMessage = validation.quantityError?.toMessage(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
        )

        AssetConditionRadioGroup(
            selectedCondition = formInput.condition,
            onConditionSelected = onConditionSelected,
            error = validation.conditionError,
        )

        ValidatedTextField(
            value = formInput.donorName,
            onValueChange = onDonorNameChange,
            label = stringResource(R.string.registration_donor_label),
            errorMessage = validation.donorNameError?.toMessage(),
            maxLength = ValidateAssetFormUseCase.DONOR_NAME_MAX_LENGTH,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done,
            ),
        )

        Button(
            onClick = onSaveClick,
            enabled = !uiState.isSaving,
            shape = RectangleShape,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(stringResource(R.string.registration_save_button))
        }
        OutlinedButton(onClick = onClearClick, shape = RectangleShape, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.registration_clear_button))
        }
    }
}

/** Lista desplegable para elegir la categoría del bien. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AssetCategoryDropdown(
    selectedCategory: AssetCategory?,
    onCategorySelected: (AssetCategory) -> Unit,
    error: AssetFieldError?,
    modifier: Modifier = Modifier,
) {
    // Si la lista está abierta o cerrada solo le importa a este componente, por eso no va al ViewModel.
    var isExpanded by rememberSaveable { mutableStateOf(false) }
    val errorMessage = error?.toMessage()

    ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = { isExpanded = it },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selectedCategory?.let { stringResource(it.labelRes()) }.orEmpty(),
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.registration_category_label)) },
            placeholder = { Text(stringResource(R.string.registration_category_placeholder)) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
            isError = errorMessage != null,
            supportingText = errorMessage?.let { message -> { Text(message) } },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
                .semantics { if (errorMessage != null) error(errorMessage) },
        )
        ExposedDropdownMenu(
            expanded = isExpanded,
            onDismissRequest = { isExpanded = false },
        ) {
            AssetCategory.entries.forEach { category ->
                DropdownMenuItem(
                    text = { Text(stringResource(category.labelRes())) },
                    onClick = {
                        onCategorySelected(category)
                        isExpanded = false
                    },
                )
            }
        }
    }
}

/** Opciones para elegir el estado del bien. Solo se puede marcar una. */
@Composable
private fun AssetConditionRadioGroup(
    selectedCondition: AssetCondition?,
    onConditionSelected: (AssetCondition) -> Unit,
    error: AssetFieldError?,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(stringResource(R.string.registration_condition_label))
        // Le indica a TalkBack que estas opciones van juntas y que solo se elige una.
        Column(Modifier.selectableGroup()) {
            AssetCondition.entries.forEach { condition ->
                Row(
                    // Toda la fila se puede tocar y mide al menos 48 dp para que sea fácil de presionar.
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .selectable(
                            selected = condition == selectedCondition,
                            onClick = { onConditionSelected(condition) },
                            role = Role.RadioButton,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // El clic lo recibe la fila, por eso el botón no tiene onClick propio.
                    RadioButton(selected = condition == selectedCondition, onClick = null)
                    Text(
                        text = stringResource(condition.labelRes()),
                        modifier = Modifier.padding(start = 8.dp),
                    )
                }
            }
        }
        error?.let {
            // Mismo tamaño y color que el error de los campos de texto.
            Text(
                text = it.toMessage(),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp),
            )
        }
    }
}
