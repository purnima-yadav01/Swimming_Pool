package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.AddressAdapter
import com.swimming.pool.customers.ui.adapters.CartAdapter
import com.swimming.pool.data.Address
import com.swimming.pool.data.CartItem
import com.swimming.pool.data.CartProduct
import com.swimming.pool.databinding.FragmentAddressBinding
import com.swimming.pool.databinding.FragmentShoppingBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ShoppingFragment : Fragment() {
    private lateinit var binding: FragmentShoppingBinding
    lateinit var adapter: CartAdapter

    // <<< Class level address list
    private val addressList = mutableListOf(
        Address(
            "Mahesh", "B-36", "SBI Bank", "Noida", "Uttar Pradesh", "201301", "8449046398", "Office"
        ), Address("Ramesh", "C-12", "Near Metro", "Delhi", "Delhi", "110092", "9876543210", "Home")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {

        // Inflate the layout for this fragment
        binding = FragmentShoppingBinding.inflate(layoutInflater, container, false)

        val cartItems = mutableListOf(
            CartItem(CartProduct("Pool Chlorine", "₹1000", R.drawable.pool_product), 1),
            CartItem(CartProduct("Pool Test Kit", "₹2000", R.drawable.pool_product2), 2)
        )

        adapter = CartAdapter(
            cartItems,
            onQuantityChange = { updateTotal(cartItems) },
            onRemove = { removedItem ->
                adapter.removeItem(removedItem)
                updateTotal(cartItems)
            })

        binding.rvMyCart.adapter = adapter
        binding.rvMyCart.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMyCart.adapter = adapter

        binding.tvChange.setOnClickListener {
            openAddressPopup()
        }

        binding.tvCoupons.setOnClickListener {
            val intent = Intent(requireContext(), ApplyCouponActivity::class.java)
            startActivity(intent)
        }

        return binding.root
    }

    interface OnShoppingBegClickListener {
      fun  onPlaceOrderClickListener()
    }

    // dialog address list
    private fun openAddressPopup() {
        val bottomSheetDialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.bottomsheet_address_list, null)
        bottomSheetDialog.setContentView(view)

        val rvAddress = view.findViewById<RecyclerView>(R.id.rvAddressList)
        val btnClose = view.findViewById<Button>(R.id.btnClose)
        val tvAddNew = view.findViewById<TextView>(R.id.tvAddNew)

        rvAddress.layoutManager = LinearLayoutManager(requireContext())

        // Adapter with Edit & Delete callbacks
        val adapter = AddressAdapter(addressList, onEditClick = { address, position ->
            Toast.makeText(requireContext(), "Edit ${address.userName}", Toast.LENGTH_SHORT).show()
            // Optional: Open edit dialog here
        }, onDeleteClick = { address, position ->
            addressList.removeAt(position)      // remove from list
            rvAddress.adapter?.notifyItemRemoved(position)
            Toast.makeText(requireContext(), "Deleted ${address.userName}", Toast.LENGTH_SHORT)
                .show()
        })

        tvAddNew.setOnClickListener {
            val intent = Intent(requireContext(), AddressActivity::class.java)
            startActivity(intent)
        }

        rvAddress.adapter = adapter

        btnClose.setOnClickListener { bottomSheetDialog.dismiss() }

        bottomSheetDialog.show()

    }

    private fun updateTotal(cartItems: List<CartItem>) {
        // Example if Product.price is a "$XX.XX" string:
        val total = cartItems.sumOf {
            it.quantity * it.product.price.replace("₹", "").toDouble()
        }
        // binding.btnCheckout.text = "Checkout (₹${"%.2f".format(total)})"

    }

}