package com.swimming.pool.customers.ui.myorders

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.CancelReasonAdapter
import com.swimming.pool.customers.ui.adapters.RelatedProductAdapter
import com.swimming.pool.customers.ui.setting.DirectSupportActivity
import com.swimming.pool.databinding.ActivityOrderDetailsBinding
import com.swimming.pool.model.CancelReasonModel
import com.swimming.pool.model.QuickActionModel

class OrderDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityOrderDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.trackOrderConst.setOnClickListener {
            val intent = Intent(this@OrderDetailsActivity, TrackOrderDetailsActivity::class.java)
            startActivity(intent)
        }

        binding.needToHelpConst.setOnClickListener {
            val intent = Intent(this@OrderDetailsActivity, DirectSupportActivity::class.java)
            startActivity(intent)
        }

        binding.orderInfoConst.setOnClickListener {

            if (binding.orderInfo.visibility == View.VISIBLE) {
                binding.orderInfo.visibility = View.GONE
            } else {
                binding.orderInfo.visibility = View.VISIBLE
            }
        }

        binding.returnTv.setOnClickListener {
            returnOrderDialog()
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
    }

    private fun returnOrderDialog() {
        val dialog = BottomSheetDialog(this, R.style.TransparentBottomSheetDialog)
        val view = LayoutInflater.from(this).inflate(R.layout.return_product_dialog, null)

        val closeBtn = view.findViewById<ImageView>(R.id.close)
        val recyclerView = view.findViewById<RecyclerView>(R.id.cancelReasonRv)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val returnReasonList = listOf(
            CancelReasonModel("Product damaged"),
            CancelReasonModel("Received wrong product"),
            CancelReasonModel("Product not as described"),
            CancelReasonModel("Poor quality"),
            CancelReasonModel("Changed mind"),
            CancelReasonModel("Arrived too late"),
            CancelReasonModel("Duplicate order")
        )

        val adapter = CancelReasonAdapter(this, returnReasonList)
        recyclerView.adapter = adapter

        closeBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.setContentView(view)
        dialog.show()
    }
}