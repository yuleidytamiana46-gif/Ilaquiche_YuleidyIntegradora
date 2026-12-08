package com.example.tamiana_yuleidy.ui.navigation

import kotlinx.serialization.Serializable

// Pantallas a las que se puede ir dentro de la app.
// Si una pantalla necesita un dato, como el menú que recibe el nombre, se usa data class.

@Serializable
object LoginRoute

@Serializable
data class MainMenuRoute(val volunteerName: String)

@Serializable
object AssetRegistrationRoute

@Serializable
object AssetListRoute
