package com.example.tamiana_yuleidy.domain.model

/** Todos los errores que puede tener un campo del formulario de registro. */
enum class AssetFieldError {
    NAME_REQUIRED,
    NAME_TOO_SHORT,
    NAME_TOO_LONG,
    CATEGORY_REQUIRED,
    QUANTITY_REQUIRED,
    QUANTITY_NOT_A_NUMBER,
    QUANTITY_OUT_OF_RANGE,
    CONDITION_REQUIRED,
    DONOR_NAME_TOO_LONG,
}
