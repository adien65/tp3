package com.btssio.ozenne.crosl.data.repository

import com.btssio.ozenne.crosl.data.dao.InscriptionDao
import com.btssio.ozenne.crosl.data.model.Inscription
import com.btssio.ozenne.crosl.data.model.InscriptionDetails
import kotlinx.coroutines.flow.Flow

class InscriptionRepository(private val inscriptionDao: InscriptionDao) {

    fun getInscriptionsByUserId(userId: String): Flow<List<Inscription>> =
        inscriptionDao.getInscriptionsByUserId(userId)

    fun getInscriptionDetails(userId: String): Flow<List<InscriptionDetails>> =
        inscriptionDao.getInscriptionDetails(userId)

    suspend fun addInscription(inscription: Inscription) {
        inscriptionDao.insertInscription(inscription)
    }

    suspend fun removeInscription(userId: String, sessionId: Int) {
        inscriptionDao.deleteInscription(userId, sessionId)
    }
}
