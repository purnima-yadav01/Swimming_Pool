package com.swimming.pool.technicians.ui.clients

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.databinding.FragmentClientsBinding
import com.swimming.pool.model.TestHistoryModel
import com.swimming.pool.technicians.ui.adapter.ClientProfileAdapter

class ClientsFragment : Fragment() {
    private var _binding: FragmentClientsBinding? = null
    private lateinit var clientProfileAdapter: ClientProfileAdapter

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val clientsViewModel = ViewModelProvider(this).get(ClientsViewModel::class.java)

        _binding = FragmentClientsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        /* val textView: TextView = binding.textNotifications
         clientsViewModel.text.observe(viewLifecycleOwner) {
             textView.text = it
         }*/

        // RecyclerView setup
        binding.clientProfileRv.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        clientProfileAdapter = ClientProfileAdapter(requireContext(),
            listOf(
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel()
            )
        )

        binding.clientProfileRv.adapter = clientProfileAdapter

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}