package com.btssio.ozenne.crosl.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.btssio.ozenne.crosl.data.model.Formation
import kotlinx.coroutines.flow.Flow

/**
 * Interface définissant les opérations autorisées sur la table des formations.
 */
@Dao
interface FormationDao {
    @Query("SELECT * FROM formations ORDER BY date ASC")
    fun getAllFormations(): Flow<List<Formation>>

    @Query("SELECT * FROM formations WHERE domaine = :domaine")
    fun getFormationsByDomaine(domaine: String): Flow<List<Formation>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(formations: List<Formation>)
}