package com.btssio.ozenne.crosl

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.btssio.ozenne.crosl.databinding.ActivityMainBinding

/**
 * Activité principale servant d'hôte pour la navigation.
 * Gère l'affichage de la barre de navigation inférieure en fonction de l'écran affiché.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Utilisation du View Binding pour accéder aux composants du layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuration du contrôleur de navigation
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Liaison de la BottomNavigationView avec le NavController
        binding.bottomNavigation.setupWithNavController(navController)

        // Gestion de la visibilité de la barre de navigation
        // On ne l'affiche pas sur l'écran de connexion
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.loginFragment -> binding.bottomNavigation.visibility = View.GONE
                else -> binding.bottomNavigation.visibility = View.VISIBLE
            }
        }
    }
}