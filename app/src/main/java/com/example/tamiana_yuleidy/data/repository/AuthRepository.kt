package com.example.tamiana_yuleidy.data.repository

import com.example.tamiana_yuleidy.data.model.Volunteer

/** Define cómo se comprueba que un voluntario puede entrar a la app. */
interface AuthRepository {

    /** Devuelve al voluntario si los datos son correctos. Si no lo son devuelve null. */
    suspend fun authenticate(username: String, password: String): Volunteer?
}
