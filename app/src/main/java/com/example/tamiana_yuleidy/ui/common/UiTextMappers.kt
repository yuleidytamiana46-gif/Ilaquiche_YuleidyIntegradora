package com.example.tamiana_yuleidy.ui.common

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.tamiana_yuleidy.R
import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition
import com.example.tamiana_yuleidy.domain.model.AssetFieldError
import com.example.tamiana_yuleidy.domain.model.AuthenticationError
import com.example.tamiana_yuleidy.domain.usecase.ValidateAssetFormUseCase

// Estas funciones convierten los valores de la app en el texto que ve el usuario.
// Así las reglas de negocio no dependen de los textos de Android.

@StringRes
fun AssetCategory.labelRes(): Int = when (this) {
    AssetCategory.FOOD -> R.string.category_food
    AssetCategory.CLOTHING -> R.string.category_clothing
    AssetCategory.MEDICINE -> R.string.category_medicine
    AssetCategory.HYGIENE -> R.string.category_hygiene
    AssetCategory.SCHOOL_SUPPLIES -> R.string.category_school_supplies
    AssetCategory.FURNITURE -> R.string.category_furniture
    AssetCategory.APPLIANCES -> R.string.category_appliances
    AssetCategory.OTHER -> R.string.category_other
}

@StringRes
fun AssetCondition.labelRes(): Int = when (this) {
    AssetCondition.NEW -> R.string.condition_new
    AssetCondition.USED_GOOD -> R.string.condition_used_good
    AssetCondition.USED_FAIR -> R.string.condition_used_fair
}

@StringRes
fun AuthenticationError.messageRes(): Int = when (this) {
    AuthenticationError.USERNAME_REQUIRED -> R.string.login_error_username_required
    AuthenticationError.PASSWORD_REQUIRED -> R.string.login_error_password_required
    AuthenticationError.INVALID_CREDENTIALS -> R.string.login_error_invalid_credentials
}

/** Arma el mensaje de error usando los mismos límites que usa la validación. */
@Composable
fun AssetFieldError.toMessage(): String = when (this) {
    AssetFieldError.NAME_REQUIRED -> stringResource(R.string.error_name_required)
    AssetFieldError.NAME_TOO_SHORT ->
        stringResource(R.string.error_name_too_short, ValidateAssetFormUseCase.NAME_MIN_LENGTH)
    AssetFieldError.NAME_TOO_LONG ->
        stringResource(R.string.error_name_too_long, ValidateAssetFormUseCase.NAME_MAX_LENGTH)
    AssetFieldError.CATEGORY_REQUIRED -> stringResource(R.string.error_category_required)
    AssetFieldError.QUANTITY_REQUIRED -> stringResource(R.string.error_quantity_required)
    AssetFieldError.QUANTITY_NOT_A_NUMBER -> stringResource(R.string.error_quantity_not_a_number)
    AssetFieldError.QUANTITY_OUT_OF_RANGE -> stringResource(
        R.string.error_quantity_out_of_range,
        ValidateAssetFormUseCase.QUANTITY_MIN,
        ValidateAssetFormUseCase.QUANTITY_MAX,
    )
    AssetFieldError.CONDITION_REQUIRED -> stringResource(R.string.error_condition_required)
    AssetFieldError.DONOR_NAME_TOO_LONG ->
        stringResource(R.string.error_donor_name_too_long, ValidateAssetFormUseCase.DONOR_NAME_MAX_LENGTH)
}
