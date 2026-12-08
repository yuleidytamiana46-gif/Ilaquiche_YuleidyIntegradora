package com.example.tamiana_yuleidy.data.repository

import com.example.tamiana_yuleidy.data.model.Volunteer
import com.example.tamiana_yuleidy.data.source.VolunteerInMemoryDataSource

/** Versión del repositorio de acceso que usa la app. Revisa las cuentas guardadas en memoria. */
class DefaultAuthRepository(
    private val volunteerDataSource: VolunteerInMemoryDataSource,
) : AuthRepository {

    override suspend fun authenticate(username: String, password: String): Volunteer? =
        volunteerDataSource.findByCredentials(username, password)
}
