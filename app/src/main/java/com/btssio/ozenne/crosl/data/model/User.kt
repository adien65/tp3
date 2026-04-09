package com.btssio.ozenne.crosl.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Représente un utilisateur (salarié ou bénévole) dans l'application.
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey val identifiant: String,
    val motDePasse: String,
    val nom: String,
    val prenom: String,
    val email: String,
    val association: String,
    val fonction: String
)