package com.btssio.ozenne.crosl.ui.catalogue

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.btssio.ozenne.crosl.data.model.FormationWithSessions
import com.btssio.ozenne.crosl.databinding.ItemFormationBinding

/**
 * Adapter pour afficher la liste des formations dans un RecyclerView.
 * Utilise ListAdapter pour des mises à jour performantes avec DiffUtil.
 */
class FormationAdapter(private val onClick: (FormationWithSessions) -> Unit) :
    ListAdapter<FormationWithSessions, FormationAdapter.FormationViewHolder>(FormationDiffCallback) {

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
        val onClick: (FormationWithSessions) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FormationWithSessions) {
            binding.apply {
                tvFormationTitle.text = item.formation.titre
                tvFormationPrice.text = "${item.formation.cout.toInt()} €"
                chipCategory.text = item.formation.domaine
                
                val firstSession = item.sessions.minByOrNull { it.date }
                if (firstSession != null) {
                    tvFormationLocation.text = firstSession.lieu
                    tvFormationDate.text = firstSession.date
                    val totalPlaces = item.sessions.sumOf { it.placesMax }
                    tvPlaces.text = "$totalPlaces places"
                } else {
                    tvFormationLocation.text = "Non défini"
                    tvFormationDate.text = "Non définie"
                    tvPlaces.text = "0 places"
                }
                tvSessionsLink.text = "${item.sessions.size} sessions ->"
                
                root.setOnClickListener { onClick(item) }
            }
        }
    }

    object FormationDiffCallback : DiffUtil.ItemCallback<FormationWithSessions>() {
        override fun areItemsTheSame(oldItem: FormationWithSessions, newItem: FormationWithSessions): Boolean {
            return oldItem.formation.id == newItem.formation.id
        }

        override fun areContentsTheSame(oldItem: FormationWithSessions, newItem: FormationWithSessions): Boolean {
            return oldItem == newItem
        }
    }
}