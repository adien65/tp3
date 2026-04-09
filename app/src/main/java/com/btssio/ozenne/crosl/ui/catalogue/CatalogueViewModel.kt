package com.btssio.ozenne.crosl.ui.catalogue

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.data.repository.FormationRepository

/**
 * ViewModel pour le catalogue des formations.
 * Gère la récupération des données et le filtrage par domaine.
 */
class CatalogueViewModel(private val repository: FormationRepository) : ViewModel() {

    // On utilise un MutableLiveData pour le domaine sélectionné
    private val _selectedDomaine = MutableLiveData<String?> (null)
    
    // La liste des formations observée en temps réel. 
    // Si _selectedDomaine change, on pourrait utiliser switchMap pour filtrer en base.
    // Pour l'instant, on récupère tout et on filtrera au niveau de l'affichage ou via une requête simple.
    val allFormations: LiveData<List<Formation>> = repository.getAllFormations().asLiveData()

    /**
     * Filtre les formations par domaine.
     * Si domaine est null ou "Tous", on récupère tout.
     */
    fun filterByDomaine(domaine: String?) {
        _selectedDomaine.value = if (domaine == "Tous") null else domaine
    }
}

/**
 * Factory pour créer le CatalogueViewModel avec son Repository.
 */
class CatalogueViewModelFactory(private val repository: FormationRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CatalogueViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CatalogueViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}