package com.btssio.ozenne.crosl.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.btssio.ozenne.crosl.data.dao.FormationDao
import com.btssio.ozenne.crosl.data.dao.UserDao
import com.btssio.ozenne.crosl.data.dao.InscriptionDao
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.data.model.User
import com.btssio.ozenne.crosl.data.model.Inscription
import com.btssio.ozenne.crosl.data.model.Session
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Formation::class, User::class, Session::class, Inscription::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun formationDao(): FormationDao
    abstract fun userDao(): UserDao
    abstract fun inscriptionDao(): InscriptionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "crosl_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback(context))
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database.userDao(), database.formationDao())
                    }
                }
            }
        }

        suspend fun populateDatabase(userDao: UserDao, formationDao: FormationDao) {
            // Création d'un utilisateur de test (Claire Martin de vos maquettes)
            val testUser = User(
                identifiant = "martin.c",
                motDePasse = "password123",
                nom = "Martin",
                prenom = "Claire",
                email = "claire.martin@asnancysport.fr",
                association = "AS Nancy Sport",
                fonction = "Responsable administratif"
            )
            userDao.insertUser(testUser)

            val formation1 = Formation(
                titre = "Gestion comptable d'une association sportive",
                domaine = "Gestion",
                description = "Principes de comptabilité associative, suivi budgétaire, obligations légales.",
                cout = 120.0
            )

            val formation2 = Formation(
                titre = "Initiation à la gestion associative",
                domaine = "Gestion",
                description = "Les bases pour gérer votre association sereinement.",
                cout = 80.0
            )

            val formation3 = Formation(
                titre = "Maitriser le logiciel GestClub",
                domaine = "Informatique",
                description = "Formation complète sur l'outil de gestion de club.",
                cout = 150.0
            )
            
            // Insert formations and get their IDs
            val ids = formationDao.insertAllFormations(listOf(formation1, formation2, formation3))
            
            val sessions = listOf(
                Session(formationId = ids[0].toInt(), date = "2025-10-05", lieu = "Nancy - Maison régionale des sports", placesMax = 20, dateLimite = "2025-09-25"),
                Session(formationId = ids[0].toInt(), date = "2025-12-10", lieu = "Metz - Maison des associations", placesMax = 15, dateLimite = "2025-11-30"),
                Session(formationId = ids[1].toInt(), date = "2025-10-12", lieu = "Metz - Maison des associations", placesMax = 20, dateLimite = "2025-10-01"),
                Session(formationId = ids[2].toInt(), date = "2025-10-19", lieu = "Metz - Salle informatique", placesMax = 10, dateLimite = "2025-10-10")
            )
            
            formationDao.insertAllSessions(sessions)
        }
    }
}