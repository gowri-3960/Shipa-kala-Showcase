package com.shilpakala.showcase.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfig: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)

        // ✅ FIXED: Proper NavController initialization
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        val navController = navHostFragment.navController

        // Top-level destinations
        appBarConfig = AppBarConfiguration(
            setOf(
                R.id.galleryFragment,
                R.id.heritageFragment,
                R.id.aboutFragment
            )
        )

        // Setup toolbar & bottom nav
        binding.topAppBar.setupWithNavController(navController, appBarConfig)
        binding.bottomNav.setupWithNavController(navController)

        // Hide bottom nav on certain screens
        navController.addOnDestinationChangedListener { _, destination, _ ->
            val hideOn = setOf(
                R.id.productDetailFragment,
                R.id.timelineFragment
            )

            binding.bottomNav.visibility =
                if (destination.id in hideOn) View.GONE else View.VISIBLE
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        val navController = navHostFragment.navController

        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}