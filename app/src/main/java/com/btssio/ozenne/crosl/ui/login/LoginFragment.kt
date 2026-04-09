package com.btssio.ozenne.crosl.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.btssio.ozenne.crosl.CroslApplication
import com.btssio.ozenne.crosl.R
import com.btssio.ozenne.crosl.databinding.FragmentLoginBinding

/**
 * Fragment gérant l'interface de connexion.
 * Observe le LoginViewModel pour réagir aux tentatives d'authentification.
 */
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    // Initialisation du ViewModel via la Factory pour injecter le repository
    private val viewModel: LoginViewModel by viewModels {
        LoginViewModelFactory((requireActivity().application as CroslApplication).userRepository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Action du bouton de connexion
        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()
            viewModel.login(username, password)
        }

        // Observation du résultat de la connexion (Le "Contrôleur" parle à la "Vue")
        viewModel.loginResult.observe(viewLifecycleOwner) { result ->
            when (result) {
                is LoginViewModel.LoginResult.Success -> {
                    // Connexion réussie : on navigue vers le catalogue
                    findNavController().navigate(R.id.action_loginFragment_to_catalogueFragment)
                }
                is LoginViewModel.LoginResult.Error -> {
                    // Erreur : on affiche un message à l'utilisateur
                    Toast.makeText(requireContext(), result.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}