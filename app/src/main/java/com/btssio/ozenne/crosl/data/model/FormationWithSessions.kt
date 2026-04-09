package com.btssio.ozenne.crosl.data.model

import androidx.room.Embedded
import androidx.room.Relation

data class FormationWithSessions(
    @Embedded val formation: Formation,
    @Relation(
        parentColumn = "id",
        entityColumn = "formationId"
    )
    val sessions: List<Session>
)
