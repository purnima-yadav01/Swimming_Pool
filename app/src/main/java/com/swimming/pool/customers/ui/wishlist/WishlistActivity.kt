package com.swimming.pool.customers.ui.wishlist

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.WishlistAdapter
import com.swimming.pool.customers.ui.shop.AddToCartActivity
import com.swimming.pool.databinding.ActivityWishlistBinding

class WishlistActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWishlistBinding
    private lateinit var viewModel: WishlistViewModel
    private lateinit var adapter: WishlistAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWishlistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.addToCartIcon.setOnClickListener {
            val intent = Intent(this@WishlistActivity, AddToCartActivity::class.java)
            startActivity(intent)
        }

        viewModel = ViewModelProvider(this).get(WishlistViewModel::class.java)

        adapter = WishlistAdapter(emptyList()) { item ->
            // Remove clicked
            viewModel.removeItem(item.id)
        }

        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(this@WishlistActivity, 2)
            adapter = this@WishlistActivity.adapter
        }

        viewModel.wishlist.observe(this) { list ->
            adapter.updateList(list)
        }
    }
}