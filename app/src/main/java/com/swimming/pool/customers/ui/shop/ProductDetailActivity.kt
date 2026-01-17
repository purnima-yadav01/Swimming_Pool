package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.QuantityAdapter
import com.swimming.pool.customers.ui.adapters.RelatedProductAdapter
import com.swimming.pool.customers.ui.wishlist.WishlistActivity
import com.swimming.pool.databinding.ActivityProductDetailBinding
import com.swimming.pool.model.QuantityModel
import com.swimming.pool.model.QuickActionModel

class ProductDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailBinding
    private lateinit var adapter: QuantityAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("product_name")
        val price = intent.getStringExtra("product_price")
        val imageRes = intent.getIntExtra("product_image", 0)
        val description = intent.getStringExtra("product_description")

        binding.imgProduct.setImageResource(imageRes)
        binding.tvName.text = name
        binding.tvPrice.text = price

        binding.tvMrp.apply {
            val numericPrice = price?.replace("₹", "")?.trim()?.toDoubleOrNull() ?: 0.0
            val mrp = numericPrice * 2
            text = "MRP ₹${mrp.toInt()}"
            paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        }

        binding.ivBack.setOnClickListener { finish() }

        binding.btnAddToCarts.setOnClickListener {
            startActivity(Intent(this, AddToCartActivity::class.java))
        }

        binding.btnBuyNow.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }

        binding.favConst.setOnClickListener {
            startActivity(Intent(this@ProductDetailActivity, WishlistActivity::class.java))
        }

        binding.reviewLayout.setOnClickListener {
            val intent = Intent(this@ProductDetailActivity, ReviewActivity::class.java)
            startActivity(intent)
        }

        binding.cartConst.setOnClickListener {
            startActivity(Intent(this, AddToCartActivity::class.java))
        }

        binding.productRelatedRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.productRelatedRecycler.adapter = RelatedProductAdapter(
            this, listOf(
                QuickActionModel(R.drawable.pool, "Pool Chemicals"),
                QuickActionModel(R.drawable.pool_product, "Pool Equipment"),
                QuickActionModel(R.drawable.pool, "Cleaning Tools"),
                QuickActionModel(R.drawable.pool_product, "Hot Tub & Spa"),
                QuickActionModel(R.drawable.pool_product2, "Filters & Pumps"),
                QuickActionModel(R.drawable.pool_product2, "Accessories")
            )
        )

        val data = ArrayList<QuantityModel>()
        data.add(QuantityModel("1000 ml", true))
        data.add(QuantityModel("2000 ml", false))
        data.add(QuantityModel("3000 ml", false))
        data.add(QuantityModel("5000 ml", false))
        data.add(QuantityModel("7000 ml", false))
        data.add(QuantityModel("10000 ml", false))

        binding.quantityRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        adapter = QuantityAdapter(this, data) { selected ->
            binding.quantityLayout.findViewById<TextView>(0)
        }

        binding.quantityRecycler.adapter = adapter
    }

}
