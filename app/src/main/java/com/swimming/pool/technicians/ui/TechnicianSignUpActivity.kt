package com.swimming.pool.technicians.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.LoginActivity
import com.swimming.pool.R
import com.swimming.pool.SignupActivity
import com.swimming.pool.databinding.ActivityTechnicianSignUpBinding

class TechnicianSignUpActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTechnicianSignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityTechnicianSignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.loginText.setOnClickListener {
            val intent = Intent(this@TechnicianSignUpActivity, LoginActivity::class.java)
            startActivity(intent)
        }

        binding.tvSignIn.setOnClickListener {
            val intent = Intent(this@TechnicianSignUpActivity, LoginActivity::class.java)
            startActivity(intent)
        }

    }
}