package com.btssio.ozenne.crosl.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.btssio.ozenne.crosl.data.model.FormationWithSessions
import com.btssio.ozenne.crosl.data.model.Inscription
import com.btssio.ozenne.crosl.data.model.User
import com.btssio.ozenne.crosl.data.repository.FormationRepository
import com.btssio.ozenne.crosl.data.repository.InscriptionRepository
import com.btssio.ozenne.crosl.data.repository.UserRepository
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class DetailViewModel(
    private val formationRepository: FormationRepository,
    private val inscriptionRepository: InscriptionRepository,
    private val userRepository: UserRepository,
    formationId: Int
) : ViewModel() {

    val currentUser: User? = userRepository.loggedInUser

    // Récupérer la formation avec ses sessions
    val formation: LiveData<FormationWithSessions> =
        formationRepository.getFormationWithSessionsById(formationId).asLiveData()

    // Surveiller les inscriptions de l'utilisateur actif
    val userInscriptions: LiveData<List<Inscription>> = 
        inscriptionRepository.getInscriptionsByUserId(currentUser?.identifiant ?: "").asLiveData()

    fun toggleInscription(sessionId: Int, isInscribed: Boolean) {
        val userId = currentUser?.identifiant ?: return
        viewModelScope.launch {
            if (isInscribed) {
                inscriptionRepository.removeInscription(userId, sessionId)
            } else {
                inscriptionRepository.addInscription(Inscription(userId = userId, sessionId = sessionId))
            }
        }
    }
}

class DetailViewModelFactory(
    private val formationRepository: FormationRepository,
    private val inscriptionRepository: InscriptionRepository,
    private val userRepository: UserRepository,
    private val formationId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DetailViewModel(formationRepository, inscriptionRepository, userRepository, formationId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
