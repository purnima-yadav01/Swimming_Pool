package com.swimming.pool.customers.ui.servicehistory

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.ServiceHistoryAdapter
import com.swimming.pool.data.ServiceHistoryModel
import com.swimming.pool.databinding.ActivityServiceHistoryBinding

class ServiceHistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityServiceHistoryBinding
    private lateinit var adapter: ServiceHistoryAdapter
    private lateinit var list: MutableList<ServiceHistoryModel>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityServiceHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rv = findViewById<RecyclerView>(R.id.rvServiceHistory)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val ivBack = findViewById<ImageView>(R.id.ivBack)

        ivBack.setOnClickListener { finish() }

         list = mutableListOf(
            ServiceHistoryModel("06 Oct 2025", "Sandeep Chauhan", "Chlorine, PH+, Algaecide", "Backyard Pool", "Completed", "INV-2025-0104"),
            ServiceHistoryModel("05 Oct 2025", "Ravi Patel", "Chlorine, Algaecide", "Frontyard Pool", "Completed", "INV-2025-0103"),
            ServiceHistoryModel("04 Oct 2025", "Vikram Singh", "PH+, Chlorine", "Club Pool", "Pending", "INV-2025-0102"),
            ServiceHistoryModel("03 Oct 2025", "Arjun Mehta", "PH-, Clarifier", "Resort Pool", "Completed", "INV-2025-0101"),
            ServiceHistoryModel("02 Oct 2025", "Rahul Sharma", "Algaecide, Chlorine", "Hotel Pool", "Pending", "INV-2025-0100"),
            ServiceHistoryModel("01 Oct 2025", "Deepak Verma", "Chlorine, PH+, Clarifier", "Community Pool", "Completed", "INV-2025-0099"),
            ServiceHistoryModel("30 Sep 2025", "Neeraj Tiwari", "PH-, Algaecide", "Farmhouse Pool", "Completed", "INV-2025-0098"),
            ServiceHistoryModel("29 Sep 2025", "Manish Kumar", "Chlorine, PH+, Clarifier", "Resort Pool", "Pending", "INV-2025-0097"),
            ServiceHistoryModel("28 Sep 2025", "Amit Sharma", "Chlorine, PH-, Algaecide", "Villa Pool", "Completed", "INV-2025-0096"),
            ServiceHistoryModel("27 Sep 2025", "Karan Yadav", "PH+, Clarifier, Algaecide", "Hotel Pool", "Completed", "INV-2025-0095")
        )

        adapter = ServiceHistoryAdapter(list)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        etSearch.addTextChangedListener { query ->
            val filtered = list.filter {
                it.technician.contains(query.toString(), true) ||
                        it.poolName.contains(query.toString(), true) ||
                        it.invoiceNo.contains(query.toString(), true)
            }
            adapter.filterList(filtered)
        }
    }
}