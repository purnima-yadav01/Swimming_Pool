package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.customers.ui.adapters.AddressAdapter
import com.swimming.pool.data.Address
import com.swimming.pool.databinding.ActivityAddressBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddressActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddressBinding
    private lateinit var addressAdapter: AddressAdapter
    private val addressList = mutableListOf<Address>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.saveAddressTvv.setOnClickListener {
            val intent = Intent(this, AddAddressActivity::class.java)
            startActivity(intent)
        }

        setupRecyclerView()
        loadDummyAddresses()

    }

    private fun setupRecyclerView() {
        addressAdapter = AddressAdapter(
            addressList,
            onEditClick = { address, position ->
                // Edit action
                val intent = Intent(this, AddAddressActivity::class.java)
              //  intent.putExtra("address", address)
                intent.putExtra("position", position)
                startActivity(intent)
            },
            onDeleteClick = { address, position ->
                // Delete action
                addressAdapter.removeItem(position)
            }
        )

        binding.saveAddressRv.apply {
            layoutManager = LinearLayoutManager(this@AddressActivity)
            adapter = addressAdapter
        }
    }

    private fun loadDummyAddresses() {
        addressList.add(
            Address(
                userName = "Purnima yadav",
                building = "Flat 101",
                street = "MG Road",
                city = "Delhi",
                state = "Delhi",
                pincode = "110001",
                mobile = "9876543210",
                workPlace = "Office"
            )
        )

        addressList.add(

            Address(

                userName = "Rahul Verma",
                building = "House 22",
                street = "Ring Road",
                city = "Mumbai",
                state = "Maharashtra",
                pincode = "400001",
                mobile = "9123456789",
                workPlace = "Home"
            )
        )

        addressAdapter.notifyDataSetChanged()
    }
}
