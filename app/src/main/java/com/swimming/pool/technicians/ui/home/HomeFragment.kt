package com.swimming.pool.technicians.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.FragmentHome2Binding
import com.swimming.pool.model.DealAndOfferModel
import com.swimming.pool.technicians.ui.RecordsActivity
import com.swimming.pool.technicians.ui.adapter.TodayServiceAdapter
import com.swimming.pool.technicians.ui.setting.TechNotificationActivity

class HomeFragment : Fragment() {
    private var _binding: FragmentHome2Binding? = null

    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        _binding = FragmentHome2Binding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.llAddTestReading.setOnClickListener {
            val intent = Intent(requireContext(), AddTestReadingActivity::class.java)
            startActivity(intent)
        }

        binding.viewDetailTv.setOnClickListener {
            val intent = Intent(requireContext(), ViewDetailsActivity::class.java)
            startActivity(intent)
        }

        binding.needAttentionCard.setOnClickListener {
            val intent = Intent(requireContext(), ActiveIssueListActivity::class.java)
            startActivity(intent)
        }

        binding.card1.setOnClickListener {
            val intent = Intent(context, StartServiceListActivity::class.java)
            startActivity(intent)
        }

        binding.viewAllList.setOnClickListener {
            val intent = Intent(context,StartServiceListActivity::class.java)
            startActivity(intent)
        }

        binding.card4.setOnClickListener {
            val intent = Intent(context, ViewTestHistoryActivity::class.java)
            startActivity(intent)
        }

        binding.notificationFrameLay.setOnClickListener {
            val intent = Intent(context, TechNotificationActivity::class.java)
            startActivity(intent)
        }

        binding.card2.setOnClickListener {
          val intent = Intent(context, RecordsActivity::class.java)
            startActivity(intent)
        }

        binding.todayListRv.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        binding.todayListRv.adapter = TodayServiceAdapter(

            requireContext(),
            listOf(
                DealAndOfferModel(R.drawable.pool, "Pool Chemicals"),
                DealAndOfferModel(R.drawable.pool_product, "Pool Cleaning"),
            )
        )

        return root

    }
   
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}