package com.btssio.ozenne.crosl.ui.catalogue

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import com.btssio.ozenne.crosl.data.model.FormationWithSessions
import com.btssio.ozenne.crosl.data.repository.FormationRepository

/**
 * ViewModel pour le catalogue des formations.
 * Gère la récupération des données et le filtrage par domaine.
 */
class CatalogueViewModel(private val repository: FormationRepository) : ViewModel() {

    data class FilterState(
        val domaine: String? = null,
        val startDate: String? = null,
        val endDate: String? = null
    )

    private val _filterState = MutableLiveData(FilterState())

    val allFormations: LiveData<List<FormationWithSessions>> = _filterState.switchMap { state ->
        repository.getFormationsFiltered(state.domaine, state.startDate, state.endDate).asLiveData()
    }

    fun filterByDomaine(domaine: String?) {
        val current = _filterState.value ?: FilterState()
        _filterState.value = current.copy(domaine = if (domaine == "Tous") null else domaine)
    }

    fun filterByDateRange(startDate: String?, endDate: String?) {
        val current = _filterState.value ?: FilterState()
        _filterState.value = current.copy(startDate = startDate, endDate = endDate)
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