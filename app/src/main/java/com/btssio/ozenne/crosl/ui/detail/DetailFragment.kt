package com.btssio.ozenne.crosl.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.btssio.ozenne.crosl.CroslApplication
import com.btssio.ozenne.crosl.R
import com.btssio.ozenne.crosl.databinding.FragmentDetailBinding
import com.btssio.ozenne.crosl.databinding.ItemSessionBinding

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    // On récupère l'argument formationId depuis navigation component
    private val formationId: Int by lazy {
        arguments?.getInt("formationId") ?: -1
    }

    private val viewModel: DetailViewModel by viewModels {
        val app = requireActivity().application as CroslApplication
        DetailViewModelFactory(
            app.formationRepository,
            app.inscriptionRepository,
            app.userRepository,
            formationId
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (viewModel.currentUser == null) {
            Toast.makeText(context, "Vous devez être connecté", Toast.LENGTH_SHORT).show()
        }

        viewModel.formation.observe(viewLifecycleOwner) { formationData ->
            if (formationData != null) {
                binding.tvDetailTitle.text = formationData.formation.titre
                binding.tvDetailSubtitle.text = formationData.formation.domaine
                binding.tvDetailCost.text = "${formationData.formation.cout.toInt()} €"
                binding.tvDetailContent.text = formationData.formation.description

                viewModel.userInscriptions.observe(viewLifecycleOwner) { listInscriptions ->
                    val inscribedSessionIds = listInscriptions.map { it.sessionId }
                    
                    binding.tvSessionsHeader.text = "SESSIONS (${formationData.sessions.size})"
                    binding.llSessionsContainer.removeAllViews()

                    for (session in formationData.sessions) {
                        val sessionBinding = ItemSessionBinding.inflate(layoutInflater, binding.llSessionsContainer, true)
                        
                        sessionBinding.tvSessionDate.text = session.date
                        sessionBinding.tvSessionPlaces.text = "${session.placesMax} places"
                        sessionBinding.tvSessionLocation.text = session.lieu
                        sessionBinding.tvSessionLimite.text = "Limite : ${session.dateLimite}"

                        val isInscribed = inscribedSessionIds.contains(session.id)
                        if (isInscribed) {
                            sessionBinding.tvSessionStatus.visibility = View.VISIBLE
                            sessionBinding.btnActionSession.text = "Se désinscrire"
                            sessionBinding.btnActionSession.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                        } else {
                            sessionBinding.tvSessionStatus.visibility = View.GONE
                            sessionBinding.btnActionSession.text = "S'inscrire"
                            sessionBinding.btnActionSession.setTextColor(resources.getColor(R.color.primary_green, null))
                        }

                        sessionBinding.btnActionSession.setOnClickListener {
                            viewModel.toggleInscription(session.id, isInscribed)
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
