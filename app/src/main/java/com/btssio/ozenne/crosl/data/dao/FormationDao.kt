package com.btssio.ozenne.crosl.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.data.model.FormationWithSessions
import com.btssio.ozenne.crosl.data.model.Session
import kotlinx.coroutines.flow.Flow

/**
 * Interface définissant les opérations autorisées sur la table des formations.
 */
@Dao
interface FormationDao {
    @Transaction
    @Query("SELECT * FROM formations")
    fun getAllFormationsWithSessions(): Flow<List<FormationWithSessions>>

    @Transaction
    @Query("SELECT * FROM formations WHERE id = :formationId")
    fun getFormationWithSessionsById(formationId: Int): Flow<FormationWithSessions>

    @Transaction
    @Query("SELECT DISTINCT f.* FROM formations f INNER JOIN sessions s ON f.id = s.formationId WHERE (:domaine IS NULL OR f.domaine = :domaine) AND (:startDate IS NULL OR s.date >= :startDate) AND (:endDate IS NULL OR s.date <= :endDate)")
    fun getFormationsFiltered(domaine: String?, startDate: String?, endDate: String?): Flow<List<FormationWithSessions>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllFormations(formations: List<Formation>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSessions(sessions: List<Session>)
}