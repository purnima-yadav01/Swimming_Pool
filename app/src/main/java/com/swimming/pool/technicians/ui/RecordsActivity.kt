package com.swimming.pool.technicians.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.RecordsAdapter
import com.swimming.pool.data.VisitModel
import com.swimming.pool.databinding.ActivityRecordsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RecordsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecordsBinding
    private lateinit var visitAdapter: RecordsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRecordsBinding.inflate(layoutInflater)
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

        val visitList = listOf(
            VisitModel("Weekly Pool Cleaning", "27 Oct 2025", "Completed"),
            VisitModel("Filter Maintenance", "27 Oct 2025", "Pending"),
            VisitModel("Chemical Balance Check", "26 Oct 2025", "Completed"),
            VisitModel("Heater Inspection", "25 Oct 2025", "Alert"),
            VisitModel("Pump Repair", "24 Oct 2025", "Pending"),
            VisitModel("Backyard Pool Cleaning", "23 Oct 2025", "Completed"),
            VisitModel("Tile Brushing", "22 Oct 2025", "Completed"),
            VisitModel("Water Testing", "21 Oct 2025", "Pending"),
            VisitModel("Chemical Additives Check", "20 Oct 2025", "Completed"),
            VisitModel("Equipment Audit", "19 Oct 2025", "Alert")
        )

        visitAdapter = RecordsAdapter(this, visitList)
        binding.recordsRv.apply {
            layoutManager = LinearLayoutManager(this@RecordsActivity)
            adapter = visitAdapter
        }
    }

}