package com.swimming.pool.technicians.ui.record

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.customers.ui.adapters.RecordsAdapter
import com.swimming.pool.data.VisitModel
import com.swimming.pool.databinding.FragmentRecordBinding

class RecordFragment : Fragment() {
    private var _binding: FragmentRecordBinding? = null
    private val binding get() = _binding!!
    private lateinit var visitAdapter: RecordsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {

        val recordViewModel = ViewModelProvider(this).get(RecordViewModel::class.java)

        _binding = FragmentRecordBinding.inflate(inflater, container, false)

        val root: View = binding.root


        setupRecyclerView()

        return root

    }

    //setUp recyclerview
    private fun setupRecyclerView() {

        val visitList = listOf(
            VisitModel("Weekly Pool Cleaning", "27 Oct 2025", "Completed"),
            VisitModel("Filter Maintenance", "27 Oct 2025", "Pending"),
            VisitModel("Chemical Balance Check", "26 Oct 2025", "Completed"),
            VisitModel("Backyard Pool Cleaning", "23 Oct 2025", "Completed"),
            VisitModel("Water Testing", "21 Oct 2025", "Pending"),
            VisitModel("Chemical Additives Check", "20 Oct 2025", "Completed"),
            VisitModel("Equipment Audit", "19 Oct 2025", "Alert"),
            VisitModel("Pump Repair", "23 Jul 2026", "Pending"),
            VisitModel("Heater Inspection", "12 Feb 2026", "Pending"),
            VisitModel("Tile Brushing", "11 Fen 2026", "Pending"),
            VisitModel("Chemical Additives Check", "20 March 2025", "Alert"),

        )

        visitAdapter = RecordsAdapter(requireContext(), visitList)
        binding.rvTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = visitAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}