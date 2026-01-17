package com.swimming.pool.technicians.ui.setting

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityUpdateTechnicianProfileBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UpdateTechnicianProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUpdateTechnicianProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityUpdateTechnicianProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

      binding.ivBack.setOnClickListener {
          finish()
      }

    }
}