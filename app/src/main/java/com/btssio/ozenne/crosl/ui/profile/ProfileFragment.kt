package com.btssio.ozenne.crosl.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.btssio.ozenne.crosl.CroslApplication
import com.btssio.ozenne.crosl.databinding.FragmentProfileBinding
import com.btssio.ozenne.crosl.databinding.ItemInscriptionBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProfileViewModel by viewModels {
        val app = requireActivity().application as CroslApplication
        ProfileViewModelFactory(app.userRepository, app.inscriptionRepository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val user = viewModel.currentUser
        if (user != null) {
            binding.tvProfileName.text = "${user.prenom} ${user.nom}"
            binding.tvProfileStatus.text = "${user.fonction} - ${user.association}"
            binding.tvEmail.text = user.email
            binding.tvAssociation.text = user.association
            binding.tvFonction.text = user.fonction

            viewModel.userInscriptions?.observe(viewLifecycleOwner) { inscriptions ->
                binding.llInscriptionsContainer.removeAllViews()
                for (insc in inscriptions) {
                    val itemBinding = ItemInscriptionBinding.inflate(layoutInflater, binding.llInscriptionsContainer, true)
                    itemBinding.tvInscTitle.text = insc.formationTitre
                    itemBinding.tvInscDate.text = insc.sessionDate
                    itemBinding.tvInscDomaine.text = "- ${insc.domaine}"
                    itemBinding.tvInscStatus.text = "${insc.statut} >"
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}