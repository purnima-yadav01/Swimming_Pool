package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.CategoryAdapter
import com.swimming.pool.customers.ui.adapters.DealAndOfferAdapter
import com.swimming.pool.customers.ui.adapters.QuickActionAdapter
import com.swimming.pool.customers.ui.adapters.RecommendedAdapter
import com.swimming.pool.customers.ui.adapters.ReorderAdapter
import com.swimming.pool.customers.ui.wishlist.WishlistActivity
import com.swimming.pool.databinding.FragmentShopBinding
import com.swimming.pool.model.CategoryModel
import com.swimming.pool.model.DealAndOfferModel
import com.swimming.pool.model.QuickActionModel
import com.swimming.pool.model.RecommendedProductModel
import com.swimming.pool.model.ReorderProductModel

class ShopFragment : Fragment() {
    private var _binding: FragmentShopBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShopBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvQuickViewAll.setOnClickListener {
            val intent = Intent(requireContext(), ViewAllProductActivity::class.java)
            startActivity(intent)
        }

        binding.tvBuyAgainViewAll.setOnClickListener {
            val intent = Intent(requireContext(), ViewAllProductActivity::class.java)
            intent.putExtra("reorder", "Reorder")
            startActivity(intent)
        }

        binding.tvDealAll.setOnClickListener {
            val intent = Intent(requireContext(), ViewAllProductActivity::class.java)
            startActivity(intent)
        }

        binding.favConst.setOnClickListener {
            val intent = Intent(requireContext(), WishlistActivity::class.java)
            startActivity(intent)
        }

        binding.cartConst.setOnClickListener {
            val intent = Intent(requireContext(), AddToCartActivity::class.java)
            startActivity(intent)
        }

        binding.tvDealAll.setOnClickListener {
            val intent = Intent(requireContext(), ViewAllOfferListActivity::class.java)
            startActivity(intent)
        }

        // Recommended
        binding.rvProducts.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        binding.rvProducts.adapter = RecommendedAdapter(
            requireContext(),
            listOf(
                RecommendedProductModel("https://via.placeholder.com/150", "Chlorine Tablets"),
                RecommendedProductModel("https://via.placeholder.com/150", "Pool Shock Treatment"),
                RecommendedProductModel("https://via.placeholder.com/150", "Algaecide"),
                RecommendedProductModel("https://via.placeholder.com/150", "Water Clarifier"),
                RecommendedProductModel("https://via.placeholder.com/150", "PH Balance Plus")
            )
        )

        // Buy Again
        binding.rvBuyAgain.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        binding.rvBuyAgain.adapter = ReorderAdapter(
            requireContext(),
            listOf(
                ReorderProductModel("https://via.placeholder.com/150", "Chlorine Tablets", "Last ordered 2 weeks ago"),
                ReorderProductModel("https://via.placeholder.com/150", "Algaecide", "Last ordered 1 month ago"),
                ReorderProductModel("https://via.placeholder.com/150", "Pool Shock", "Last ordered 3 weeks ago"),
                ReorderProductModel("https://via.placeholder.com/150", "Test Strips", "Last ordered 2 months ago"),
                ReorderProductModel("https://via.placeholder.com/150", "Clarifier", "Last ordered 10 days ago")
            )
        )

        //Quick Actions
        binding.rvQuickAction.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        binding.rvQuickAction.adapter = QuickActionAdapter(
            requireContext(),
            listOf(
                QuickActionModel(R.drawable.pool, "Test Kits"),
                QuickActionModel(R.drawable.pool, "Chemicals"),
                QuickActionModel(R.drawable.pool, "Equipment"),
                QuickActionModel(R.drawable.pool, "Track Orders"),
                QuickActionModel(R.drawable.pool, "Support")
            )
        )

        val categoryList = listOf(
            CategoryModel(R.drawable.pool, "Pool Chemicals"),
            CategoryModel(R.drawable.pool, "Equipment"),
            CategoryModel(R.drawable.pool, "Pool & Accessories"),
            CategoryModel(R.drawable.pool, "Hot Tub & Spa"),
            CategoryModel(R.drawable.pool, "Support")
        )

        val categoryAdapter = CategoryAdapter(requireContext(), categoryList)

        binding.rvCategory.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.rvCategory.adapter = categoryAdapter

        binding.tvCategoryViewAll.text = "Show More"

        binding.tvCategoryViewAll.setOnClickListener {
            categoryAdapter.toggleShowMore()
            binding.tvCategoryViewAll.text =
                if (categoryAdapter.isExpanded()) "Show Less" else "Show More"
        }

        // category
        binding.rvDealAndOffer.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        binding.rvDealAndOffer.adapter = DealAndOfferAdapter(

            requireContext(),
            listOf (
                DealAndOfferModel(R.drawable.pool, "Pool Chemicals"),
                DealAndOfferModel(R.drawable.pool_product, "Equipment"),
                DealAndOfferModel(R.drawable.pool, "Pool & Accessories"),
                DealAndOfferModel(R.drawable.pool_product, "Hot Tub & Spa"),
                DealAndOfferModel(R.drawable.pool_product2, "Support")
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
