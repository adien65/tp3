package com.btssio.ozenne.crosl.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableCornerSize
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.btssio.ozenne.crosl.data.model.User
import com.btssio.ozenne.crosl.data.repository.UserRepository
import kotlinx.coroutines.launch

/**
 * ViewModel pour l'écran de connexion.
 * Gère la logique métier de l'authentification et expose l'état à la vue.
 */
class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _loginResult.value = LoginResult.Error("Veuillez remplir tous les champs")
            return
        }

        viewModelScope.launch {
            val user = repository.login(username, password)
            if (user != null) {
                _loginResult.value = LoginResult.Success(user)
            } else {
                _loginResult.value = LoginResult.Error("Identifiant ou mot de passe incorrect")
            }
        }
    }

    /**
     * Scelle les résultats possibles de la connexion pour une gestion propre dans la Vue.
     */
    sealed class LoginResult {
        data class Success(val user: User) : LoginResult()
        data class Error(val message: String) : LoginResult()
    }
}

/**
 * Factory pour créer le LoginViewModel avec son Repository.
 */
class LoginViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}