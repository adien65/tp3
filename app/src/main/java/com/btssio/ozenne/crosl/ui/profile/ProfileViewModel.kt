package com.btssio.ozenne.crosl.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.btssio.ozenne.crosl.data.model.InscriptionDetails
import com.btssio.ozenne.crosl.data.model.User
import com.btssio.ozenne.crosl.data.repository.InscriptionRepository
import com.btssio.ozenne.crosl.data.repository.UserRepository

class ProfileViewModel(
    private val userRepository: UserRepository,
    private val inscriptionRepository: InscriptionRepository
) : ViewModel() {

    val currentUser: User? = userRepository.loggedInUser

    val userInscriptions: LiveData<List<InscriptionDetails>>? =
        currentUser?.identifiant?.let {
            inscriptionRepository.getInscriptionDetails(it).asLiveData()
        }
}

class ProfileViewModelFactory(
    private val userRepository: UserRepository,
    private val inscriptionRepository: InscriptionRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(userRepository, inscriptionRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
