package com.swimming.pool.customers.ui.shop

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.ProductListAdapter
import com.swimming.pool.databinding.ActivityViewAllProductBinding
import com.swimming.pool.model.QuickActionModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ViewAllProductActivity : AppCompatActivity() {
    private lateinit var binding: ActivityViewAllProductBinding
    private var reOrder = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityViewAllProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        window.statusBarColor = ContextCompat.getColor(this, R.color.lights_blue)

        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = true

         reOrder = intent.getStringExtra("reorder").toString()

        binding.titleTv.text = reOrder

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.productListRv.layoutManager = GridLayoutManager(this, 2)

        binding.productListRv.adapter = ProductListAdapter(
            this, listOf(
                QuickActionModel(R.drawable.pool, "Pool Chemicals"),
                QuickActionModel(R.drawable.pool_product, "Pool Equipment"),
                QuickActionModel(R.drawable.pool, "Cleaning Tools"),
                QuickActionModel(R.drawable.pool_product, "Hot Tub & Spa"),
                QuickActionModel(R.drawable.pool_product2, "Filters & Pumps"),
                QuickActionModel(R.drawable.pool_product2, "Accessories")
            )
        )

    }
}