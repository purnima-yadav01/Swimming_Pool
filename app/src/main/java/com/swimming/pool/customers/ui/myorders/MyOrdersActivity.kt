package com.swimming.pool.customers.ui.myorders

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.OrdersAdapter
import com.swimming.pool.data.Order
import com.swimming.pool.databinding.ActivityMyOrdersBinding

class MyOrdersActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMyOrdersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMyOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        val sampleOrders = listOf(
            Order("1234", "16/04/2024", "John Doe", "$100.00"),
            Order("1233", "12/04/2024", "Alice Smith", "$150.00"),
            Order("1232", "10/04/2024", "Bob Johnson", "$250.00")
        )

        binding.rvOrders.apply {
            layoutManager = LinearLayoutManager(this@MyOrdersActivity)
            adapter = OrdersAdapter(this@MyOrdersActivity, sampleOrders)
        }
    }
}