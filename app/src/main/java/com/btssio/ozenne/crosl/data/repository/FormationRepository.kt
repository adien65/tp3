package com.btssio.ozenne.crosl.data.repository

import com.btssio.ozenne.crosl.data.dao.FormationDao
import com.btssio.ozenne.crosl.data.model.Formation
import kotlinx.coroutines.flow.Flow

/**
 * Repository gérant l'accès aux données des formations.
 */
class FormationRepository(private val formationDao: FormationDao) {

    /**
     * Récupère toutes les formations sous forme de Flow (flux de données en temps réel).
     */
    fun getAllFormations(): Flow<List<Formation>> = formationDao.getAllFormations()

    /**
     * Récupère les formations filtrées par domaine.
     */
    fun getFormationsByDomaine(domaine: String): Flow<List<Formation>> = 
        formationDao.getFormationsByDomaine(domaine)

    /**
     * Insère une liste de formations (utile pour l'initialisation).
     */
    suspend fun insertFormations(formations: List<Formation>) {
        formationDao.insertAll(formations)
    }
}