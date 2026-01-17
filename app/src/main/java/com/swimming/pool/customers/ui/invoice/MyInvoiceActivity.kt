package com.swimming.pool.customers.ui.invoice

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.InvoiceAdapter
import com.swimming.pool.data.InvoiceModel
import com.swimming.pool.databinding.ActivityMyInvoiceBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MyInvoiceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMyInvoiceBinding
    private lateinit var invoiceAdapter: InvoiceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_my_invoice)
        binding = ActivityMyInvoiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()

        binding.ivBack.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {

        val invoiceList = listOf (

            InvoiceModel("INV-2025-00045", "6 Oct 2025", "Sandeep Jaat", "Jaat Residence Pool", "Paid"),
            InvoiceModel("INV-2025-00046", "7 Oct 2025", "Amit Sharma", "Elite Pool", "Paid"),
            InvoiceModel("INV-2025-00047", "8 Oct 2025", "Rahul Verma", "Green Villa Pool", "Unpaid"),
            InvoiceModel("INV-2025-00048", "9 Oct 2025", "Neha Gupta", "Sunshine Apartments Pool", "Paid"),
            InvoiceModel("INV-2025-00049", "10 Oct 2025", "Ravi Singh", "Blue Lagoon Pool", "Paid"),
            InvoiceModel("INV-2025-00050", "11 Oct 2025", "Karan Mehta", "Silver Oak Pool", "Unpaid"),
            InvoiceModel("INV-2025-00051", "12 Oct 2025", "Anjali Sharma", "Emerald Pool House", "Paid"),
            InvoiceModel("INV-2025-00052", "13 Oct 2025", "Deepak Yadav", "Palm City Pool", "Paid"),
            InvoiceModel("INV-2025-00053", "14 Oct 2025", "Rohit Sinha", "Garden View Pool", "Unpaid"),
            InvoiceModel("INV-2025-00054", "15 Oct 2025", "Pooja Patel", "Lakeview Pool", "Paid"),
            InvoiceModel("INV-2025-00055", "16 Oct 2025", "Vikas Kumar", "Greenwood Pool", "Paid"),
            InvoiceModel("INV-2025-00056", "17 Oct 2025", "Sneha Bansal", "Royal Heights Pool", "Unpaid"),
            InvoiceModel("INV-2025-00057", "18 Oct 2025", "Aarav Joshi", "Sunset Pool Villas", "Paid"),
            InvoiceModel("INV-2025-00058", "19 Oct 2025", "Isha Sharma", "Palm Residency Pool", "Paid"),
            InvoiceModel("INV-2025-00059", "20 Oct 2025", "Arjun Kapoor", "Blueberry Pool", "Unpaid")

        )

        invoiceAdapter = InvoiceAdapter(this,invoiceList)
        binding.rvInvoices.apply {
            layoutManager = LinearLayoutManager(this@MyInvoiceActivity)
            adapter = invoiceAdapter
        }
    }
}

