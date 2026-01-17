package com.swimming.pool.customers.ui.home

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityCalculateChemicalBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CalculateChemicalActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalculateChemicalBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCalculateChemicalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnCalculate.setOnClickListener {

            if (binding.recommendedConst.visibility == View.VISIBLE) {
                binding.recommendedConst.visibility = View.GONE

            } else {
                binding.recommendedConst.visibility = View.VISIBLE
            }
        }

    }
}