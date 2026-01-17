package com.swimming.pool.customers.ui.myorders

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.OrderStatusAdapter
import com.swimming.pool.databinding.ActivityTrackOrderDetailsBinding
import com.swimming.pool.model.OrderStatusModel
import com.swimming.pool.model.StatusState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TrackOrderDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTrackOrderDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityTrackOrderDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

         binding.ivBack.setOnClickListener {
             finish()
         }

        setupOrderStatus()
    }

    private fun setupOrderStatus() {

        val statusList = listOf(
            OrderStatusModel(
                title = "Order Placed",
                date = "Fri, 12 Dec • 10:30 AM",
                state = StatusState.COMPLETED
            ),
            OrderStatusModel(
                title = "Packed",
                date = "Fri, 12 Dec • 02:00 PM",
                state = StatusState.ACTIVE
            ),
            OrderStatusModel(
                title = "Out for Delivery",
                date = "Sat, 13 Dec • 09:00 AM",
                state = StatusState.PENDING
            ),
            OrderStatusModel(
                title = "Delivered",
                date = "Expected by 13 Dec",
                state = StatusState.PENDING
            )
        )


        binding.rvOrderStatus.layoutManager = LinearLayoutManager(this)
        binding.rvOrderStatus.adapter =
            OrderStatusAdapter(this, statusList)
    }

}