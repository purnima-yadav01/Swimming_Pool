package com.swimming.pool.customers.ui.setting

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.ChangePasswordActivity
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityDirectSupportBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DirectSupportActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDirectSupportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDirectSupportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }


        binding.cardDirectSupport.setOnClickListener {
            val intent = Intent(this, DirectSupportActivity::class.java)
            startActivity(intent)
        }

    }
}