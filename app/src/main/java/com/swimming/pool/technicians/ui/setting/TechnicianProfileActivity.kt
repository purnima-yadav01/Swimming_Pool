package com.swimming.pool.technicians.ui.setting

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityTechnicianProfileBinding

class TechnicianProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTechnicianProfileBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityTechnicianProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       binding.ivBack.setOnClickListener {
           finish()
       }

        binding.btnEditProfile.setOnClickListener {
            val intent = Intent(this@TechnicianProfileActivity, UpdateTechnicianProfileActivity::class.java)
            startActivity(intent)
        }

    }
}