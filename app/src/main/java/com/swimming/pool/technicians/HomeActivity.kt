package com.swimming.pool.technicians

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView: BottomNavigationView = findViewById(R.id.home_nav_view)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.container)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        // ✅ NavHostFragment find karo
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_home) as NavHostFragment

        val navController = navHostFragment.navController

        // ✅ BottomNav setup
        navView.setupWithNavController(navController)

        Log.d("MainActivity", "Root NavGraph startDest = ${navHostFragment.navController.graph.startDestinationId}")

        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    navController.popBackStack(R.id.navigation_home, false)
                    true
                }
                R.id.navigation_record -> {
                    navController.popBackStack(R.id.navigation_record, false)
                    navController.navigate(R.id.navigation_record)
                    true
                }
                R.id.navigation_clients -> {
                    navController.popBackStack(R.id.navigation_clients, false)
                    navController.navigate(R.id.navigation_clients)
                    true
                }

                R.id.navigation_setting -> {
                    navController.popBackStack(R.id.navigation_setting, false)
                    navController.navigate(R.id.navigation_setting)
                    true
                }
                else -> false
            }
        }
    }
}
