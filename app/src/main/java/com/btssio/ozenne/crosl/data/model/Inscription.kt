package com.btssio.ozenne.crosl.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "inscriptions",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["identifiant"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Session::class,
            parentColumns = ["id"],
            childColumns = ["sessionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["userId", "sessionId"], unique = true),
        Index(value = ["sessionId"])
    ]
)
data class Inscription(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val sessionId: Int,
    val statut: String = "Validée"
)
