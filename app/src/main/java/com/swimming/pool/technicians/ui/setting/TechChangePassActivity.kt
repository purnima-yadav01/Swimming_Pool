package com.swimming.pool.technicians.ui.setting

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.MainActivity
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityTechChangePassBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TechChangePassActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTechChangePassBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityTechChangePassBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

      binding.ivBack.setOnClickListener {
          finish()
      }

        binding.resetPassBtn.setOnClickListener {
            val intent = Intent(this@TechChangePassActivity, MainActivity::class.java)
            startActivity(intent)
        }
    }
}