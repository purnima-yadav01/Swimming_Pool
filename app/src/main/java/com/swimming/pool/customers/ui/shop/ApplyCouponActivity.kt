package com.swimming.pool.customers.ui.shop

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.CouponAdapter
import com.swimming.pool.customers.ui.adapters.RecommendedAdapter
import com.swimming.pool.databinding.ActivityApplyCouponBinding
import com.swimming.pool.model.DealAndOfferModel
import com.swimming.pool.model.RecommendedProductModel
import com.swimming.pool.model.TestHistoryModel

class ApplyCouponActivity : AppCompatActivity() {
    private lateinit var binding: ActivityApplyCouponBinding
    private lateinit var adapter: CouponAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityApplyCouponBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.applyCouponBtn.setOnClickListener {
            finish()
        }

        binding.couponListRv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.couponListRv.adapter = CouponAdapter(
            this, listOf(
                TestHistoryModel(), TestHistoryModel(), TestHistoryModel()

            )
        )
    }
}