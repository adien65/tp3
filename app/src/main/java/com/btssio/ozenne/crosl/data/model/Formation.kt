package com.btssio.ozenne.crosl.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Représente une formation dans la base de données Room.
 */
@Entity(tableName = "formations")
data class Formation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titre: String,
    val domaine: String,
    val description: String,
    val cout: Double,
    val date: String,
    val lieu: String,
    val placesDisponibles: Int
)