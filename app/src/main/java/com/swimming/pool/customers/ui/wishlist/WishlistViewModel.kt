package com.swimming.pool.customers.ui.wishlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.swimming.pool.R
import com.swimming.pool.data.Product
import com.swimming.pool.data.WishlistItem


class WishlistViewModel : ViewModel() {
    private val _wishlist = MutableLiveData<List<WishlistItem>>()
    val wishlist: LiveData<List<WishlistItem>> = _wishlist

    init {
        // Sample data for demo
        _wishlist.value = listOf(
            WishlistItem("1", "Pool Chlorine", 29.99, R.drawable.pool_product),
            WishlistItem("2", "Pool Test Kit", 19.99, R.drawable.pool_product2),
            WishlistItem("3", "Floating Thermometer", 9.49, R.drawable.poolthermometer),
            WishlistItem("4", "Automatic Pool Cleaner", 199.99, R.drawable.poolcleaner),
            WishlistItem("5", "Pool Skimmer Net", 14.99, R.drawable.poolskimmer),
            WishlistItem("6", "Inflatable Lounger", 39.99, R.drawable.poollounger),
            WishlistItem("7","Pool Pump Motor", 249.00, R.drawable.poolpump),
            WishlistItem("8","Algaecide 1L", 24.50, R.drawable.poolalgaecide),
            WishlistItem("9","Replacement Filter Cartridge", 34.99, R.drawable.poolfilter),
            WishlistItem("10","LED Pool Light", 59.99, R.drawable.poolledlight),
            WishlistItem("11","Pool Vacuum Hose", 45.00, R.drawable.poolvacuumhose)
        )
    }

    fun removeItem(id: String) {
        _wishlist.value = _wishlist.value?.filterNot { it.id == id }
    }
}
