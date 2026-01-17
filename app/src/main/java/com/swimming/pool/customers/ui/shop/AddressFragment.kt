package com.swimming.pool.customers.ui.shop

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.customers.ui.adapters.EstimateDeliveryAdapter
import com.swimming.pool.databinding.FragmentAddressBinding
import com.swimming.pool.model.TestHistoryModel


class AddressFragment : Fragment() {
    private lateinit var binding: FragmentAddressBinding
    private lateinit var adapter: EstimateDeliveryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {

        // Inflate the layout for this fragment
        binding = FragmentAddressBinding.inflate(layoutInflater, container, false)

        binding.deliveryEstimateRv.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        binding.deliveryEstimateRv.adapter = EstimateDeliveryAdapter(
            requireContext(),
            listOf(
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel()
            )
        )

        return binding.root
    }

}