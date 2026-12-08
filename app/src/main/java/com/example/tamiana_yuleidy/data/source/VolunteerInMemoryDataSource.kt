package com.example.tamiana_yuleidy.data.source

import com.example.tamiana_yuleidy.data.model.Volunteer

/**
 * Cuentas de voluntarios que pueden entrar a la app.
 * Las contraseñas están escritas aquí solo porque es un proyecto de clase.
 * En una app real se usaría un servicio como Firebase Auth.
 */
class VolunteerInMemoryDataSource {

    // A cada usuario le corresponde su contraseña y sus datos.
    private val registeredAccounts: Map<String, Pair<String, Volunteer>> = mapOf(
        "voluntario" to ("familia2026" to Volunteer("voluntario", "Voluntario de turno")),
        "admin" to ("inventario2026" to Volunteer("admin", "Coordinación de inventario")),
    )

    /** Devuelve al voluntario si el usuario y la contraseña coinciden. Si no coinciden devuelve null. */
    fun findByCredentials(username: String, password: String): Volunteer? {
        val account = registeredAccounts[username] ?: return null
        val (storedPassword, volunteer) = account
        return if (storedPassword == password) volunteer else null
    }
}
