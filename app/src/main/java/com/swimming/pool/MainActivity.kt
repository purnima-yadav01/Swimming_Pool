package com.swimming.pool

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnGuestHouse.setOnClickListener {
            val userType = 0
            SwimmingPool.encryptedPrefs.userType = userType.toString()
            val intent = Intent(this, LoginActivity::class.java)
            //intent.putExtra("userType", 0) //  Guest House ke liye 0
            startActivity(intent)
        }

        binding.btnCustomer.setOnClickListener {
            val userType = 1
            SwimmingPool.encryptedPrefs.userType = userType.toString()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

    }
}