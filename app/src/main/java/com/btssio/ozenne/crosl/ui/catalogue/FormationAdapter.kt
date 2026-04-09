package com.btssio.ozenne.crosl.ui.catalogue

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.btssio.ozenne.crosl.data.model.Formation
import com.btssio.ozenne.crosl.databinding.ItemFormationBinding

/**
 * Adapter pour afficher la liste des formations dans un RecyclerView.
 * Utilise ListAdapter pour des mises à jour performantes avec DiffUtil.
 */
class FormationAdapter(private val onClick: (Formation) -> Unit) :
    ListAdapter<Formation, FormationAdapter.FormationViewHolder>(FormationDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FormationViewHolder {
        val binding = ItemFormationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FormationViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: FormationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class FormationViewHolder(
        private val binding: ItemFormationBinding,
        val onClick: (Formation) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(formation: Formation) {
            binding.apply {
                tvFormationTitle.text = formation.titre
                tvFormationPrice.text = "${formation.cout.toInt()} €"
                tvFormationLocation.text = formation.lieu
                tvFormationDate.text = formation.date
                tvPlaces.text = "${formation.placesDisponibles} places"
                chipCategory.text = formation.domaine
                
                root.setOnClickListener { onClick(formation) }
            }
        }
    }

    object FormationDiffCallback : DiffUtil.ItemCallback<Formation>() {
        override fun areItemsTheSame(oldItem: Formation, newItem: Formation): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Formation, newItem: Formation): Boolean {
            return oldItem == newItem
        }
    }
}