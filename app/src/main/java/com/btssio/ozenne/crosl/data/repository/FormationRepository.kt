package com.btssio.ozenne.crosl.data.repository

import com.btssio.ozenne.crosl.data.dao.FormationDao
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.data.model.FormationWithSessions
import com.btssio.ozenne.crosl.data.model.Session
import kotlinx.coroutines.flow.Flow

/**
 * Repository gérant l'accès aux données des formations.
 */
class FormationRepository(private val formationDao: FormationDao) {

    /**
     * Récupère toutes les formations avec leurs sessions.
     */
    fun getAllFormations(): Flow<List<FormationWithSessions>> = formationDao.getAllFormationsWithSessions()

    /**
     * Récupère une formation spécifique avec ses sessions.
     */
    fun getFormationWithSessionsById(formationId: Int): Flow<FormationWithSessions> =
        formationDao.getFormationWithSessionsById(formationId)

    /**
     * Récupère les formations filtrées par domaine et/ou dates.
     */
    fun getFormationsFiltered(domaine: String?, startDate: String?, endDate: String?): Flow<List<FormationWithSessions>> = 
        formationDao.getFormationsFiltered(domaine, startDate, endDate)

    /**
     * Insère une liste de formations et de sessions (utile pour l'initialisation).
     */
    suspend fun insertFormationsAndSessions(formations: List<Formation>, sessions: List<Session>) {
        val ids = formationDao.insertAllFormations(formations)
        // ... Logique manuelle si needed, mais AppDatabase gère l'init.
    }
}