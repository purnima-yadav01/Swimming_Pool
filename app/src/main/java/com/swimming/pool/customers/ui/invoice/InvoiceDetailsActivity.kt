package com.swimming.pool.customers.ui.invoice

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityInvoiceDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class InvoiceDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInvoiceDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityInvoiceDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get data passed from previous activity
        val invoiceNo = intent.getStringExtra("invoiceNo") ?: "N/A"
        val date = intent.getStringExtra("date") ?: "N/A"
        val technician = intent.getStringExtra("technician") ?: "N/A"
        val pool = intent.getStringExtra("pool") ?: "N/A"
        val status = intent.getStringExtra("status") ?: "N/A"

        // Set text
        binding.tvInvoiceNo.text = invoiceNo
        binding.tvDate.text = date
        binding.tvTechnician.text = technician
        binding.tvPool.text = pool
        binding.tvStatus.text = status

        if (status.equals("Paid", true)) {
            binding.tvStatus.setTextColor(getColor(android.R.color.holo_green_dark))
        } else {
            binding.tvStatus.setTextColor(getColor(android.R.color.holo_red_dark))
        }

        // Click listeners
        binding.ivBack.setOnClickListener { finish() }

        binding.btnDownloadPdf.setOnClickListener {

        }

        binding.btnContactSupport.setOnClickListener {

        }
    }
}