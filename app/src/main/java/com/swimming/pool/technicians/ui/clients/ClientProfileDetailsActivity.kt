package com.swimming.pool.technicians.ui.clients

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityClientProfileDetailsBinding
import com.swimming.pool.technicians.ui.home.StartServiceActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ClientProfileDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityClientProfileDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityClientProfileDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       binding.ivBack.setOnClickListener {
           finish()
       }

        binding.btnStartReport.setOnClickListener {
            val intent = Intent(this@ClientProfileDetailsActivity, StartServiceActivity::class.java)
            startActivity(intent)
        }

    }
}