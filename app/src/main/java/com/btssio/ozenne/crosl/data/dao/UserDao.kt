package com.btssio.ozenne.crosl.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.btssio.ozenne.crosl.data.model.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE identifiant = :id AND motDePasse = :pwd LIMIT 1")
    suspend fun login(id: String, pwd: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)
}