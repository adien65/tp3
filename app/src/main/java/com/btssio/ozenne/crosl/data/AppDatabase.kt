package com.btssio.ozenne.crosl.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.btssio.ozenne.crosl.data.dao.FormationDao
import com.btssio.ozenne.crosl.data.dao.UserDao
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.data.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Formation::class, User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun formationDao(): FormationDao
    abstract fun userDao(): UserDao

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

            // Quelques formations de test
            val list = listOf(
                Formation(
                    titre = "Gestion comptable d'une association",
                    domaine = "Gestion",
                    description = "Principes de comptabilité associative, suivi budgétaire...",
                    cout = 120.0,
                    date = "2025-10-05",
                    lieu = "Nancy - Maison régionale des sports",
                    placesDisponibles = 20
                ),
                Formation(
                    titre = "Initiation à la gestion associative",
                    domaine = "Gestion",
                    description = "Les bases pour gérer votre association sereinement.",
                    cout = 80.0,
                    date = "2025-10-12",
                    lieu = "Metz - Maison des associations",
                    placesDisponibles = 15
                ),
                Formation(
                    titre = "Maitriser le logiciel GestClub",
                    domaine = "Informatique",
                    description = "Formation complète sur l'outil de gestion de club.",
                    cout = 150.0,
                    date = "2025-11-15",
                    lieu = "Metz - Salle informatique",
                    placesDisponibles = 10
                )
            )
            formationDao.insertAll(list)
        }
    }
}