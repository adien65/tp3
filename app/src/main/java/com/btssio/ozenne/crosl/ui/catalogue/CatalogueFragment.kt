package com.btssio.ozenne.crosl.ui.catalogue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.btssio.ozenne.crosl.CroslApplication
import com.btssio.ozenne.crosl.databinding.FragmentCatalogueBinding

class CatalogueFragment : Fragment() {

    private var _binding: FragmentCatalogueBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CatalogueViewModel by viewModels {
        CatalogueViewModelFactory((requireActivity().application as CroslApplication).formationRepository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogueBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = FormationAdapter { formationWithSessions ->
            val bundle = android.os.Bundle().apply {
                putInt("formationId", formationWithSessions.formation.id)
            }
            findNavController().navigate(com.btssio.ozenne.crosl.R.id.action_catalogueFragment_to_detailFragment, bundle)
        }
        binding.rvFormations.adapter = adapter

        viewModel.allFormations.observe(viewLifecycleOwner) { formations ->
            adapter.submitList(formations)
        }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<com.google.android.material.chip.Chip>(checkedIds.first())
                viewModel.filterByDomaine(chip.text.toString())
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}