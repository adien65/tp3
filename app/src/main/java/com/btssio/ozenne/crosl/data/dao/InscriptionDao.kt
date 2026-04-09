package com.btssio.ozenne.crosl.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.btssio.ozenne.crosl.data.model.Inscription
import com.btssio.ozenne.crosl.data.model.InscriptionDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface InscriptionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInscription(inscription: Inscription)

    @Query("DELETE FROM inscriptions WHERE userId = :userId AND sessionId = :sessionId")
    suspend fun deleteInscription(userId: String, sessionId: Int)
    
    @Query("SELECT * FROM inscriptions WHERE userId = :userId")
    fun getInscriptionsByUserId(userId: String): Flow<List<Inscription>>

    @Query("""
        SELECT f.titre AS formationTitre, s.date AS sessionDate, f.domaine AS domaine, i.statut AS statut 
        FROM inscriptions i 
        INNER JOIN sessions s ON i.sessionId = s.id 
        INNER JOIN formations f ON s.formationId = f.id 
        WHERE i.userId = :userId
    """)
    fun getInscriptionDetails(userId: String): Flow<List<InscriptionDetails>>
}
