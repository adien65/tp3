package com.btssio.ozenne.crosl.data.repository

import com.btssio.ozenne.crosl.data.dao.UserDao
import com.btssio.ozenne.crosl.data.model.User

/**
 * Repository gérant les opérations liées aux utilisateurs.
 */
class UserRepository(private val userDao: UserDao) {
    
    /**
     * Tente de connecter un utilisateur avec ses identifiants.
     * @return L'utilisateur si trouvé, null sinon.
     */
    suspend fun login(id: String, pwd: String): User? {
        return userDao.login(id, pwd)
    }
}