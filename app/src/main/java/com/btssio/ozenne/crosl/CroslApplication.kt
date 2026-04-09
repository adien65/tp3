package com.btssio.ozenne.crosl

import android.app.Application
import com.btssio.ozenne.crosl.data.AppDatabase
import com.btssio.ozenne.crosl.data.repository.FormationRepository
import com.btssio.ozenne.crosl.data.repository.UserRepository
import com.btssio.ozenne.crosl.data.repository.InscriptionRepository

/**
 * Classe Application personnalisée. 
 * Sert de point d'entrée pour initialiser les dépendances globales (Base de données, Repositories).
 */
class CroslApplication : Application() {

    // Initialisation "lazy" pour optimiser les ressources
    val database by lazy { AppDatabase.getDatabase(this) }
    
    val userRepository by lazy { UserRepository(database.userDao()) }
    
    val formationRepository by lazy { FormationRepository(database.formationDao()) }
    
    val inscriptionRepository by lazy { InscriptionRepository(database.inscriptionDao()) }
}