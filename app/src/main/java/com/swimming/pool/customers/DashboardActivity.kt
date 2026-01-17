package com.swimming.pool.customers

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.swimming.pool.R
import com.swimming.pool.customers.ui.home.HomeFragment
import com.swimming.pool.databinding.ActivityDashboardBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView: BottomNavigationView = findViewById(R.id.nav_view)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.container)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        // NavHostFragment find karo
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_dashboard) as NavHostFragment

        val navController = navHostFragment.navController

        // BottomNav setup
        navView.setupWithNavController(navController)

        Log.d(
            "MainActivity",
            "Root NavGraph startDest = ${navHostFragment.navController.graph.startDestinationId}"
        )

        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    navController.popBackStack(R.id.navigation_home, false)
                    true
                }

                R.id.navigation_tasks -> {
                    navController.popBackStack(R.id.navigation_tasks, false)
                    navController.navigate(R.id.navigation_tasks)
                    true
                }

                R.id.navigation_shop -> {
                    navController.popBackStack(R.id.navigation_shop, false)
                    navController.navigate(R.id.navigation_shop)
                    true
                }

                R.id.navigation_profile -> {
                    navController.popBackStack(R.id.navigation_profile, false)
                    navController.navigate(R.id.navigation_profile)
                    true
                }

                else -> false
            }
        }
    }

    @SuppressLint("GestureBackNavigation")

    override fun onBackPressed() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_dashboard)
        val currentFragment = navHostFragment?.childFragmentManager?.fragments?.firstOrNull()

        if (currentFragment !is HomeFragment) {
            // If current fragment is not Home, go to Home
            binding.navView.selectedItemId = R.id.navigation_home

        } else {
            // If already on Home, exit app
            super.onBackPressed()
        }
    }
}