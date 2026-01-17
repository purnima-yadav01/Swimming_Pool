package com.swimming.pool.technicians.ui.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityStartServiceListBinding
import com.swimming.pool.model.DealAndOfferModel
import com.swimming.pool.technicians.ui.adapter.TodayServiceAdapter

class StartServiceListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStartServiceListBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityStartServiceListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.startServiceRv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.startServiceRv.adapter = TodayServiceAdapter(

            this,
            listOf(
                DealAndOfferModel(R.drawable.pool, "Pool Chemicals"),
                DealAndOfferModel(R.drawable.pool_product, "Pool Cleaning"),
                DealAndOfferModel(R.drawable.pool_product, "Pool Chemicals"),
                DealAndOfferModel(R.drawable.pool_product, "Pool Chemicals"),
                DealAndOfferModel(R.drawable.pool_product, "Pool Chemicals"),
            )
        )

    }
}