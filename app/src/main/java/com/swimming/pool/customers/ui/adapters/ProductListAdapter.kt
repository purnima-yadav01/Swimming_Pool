package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R
import com.swimming.pool.customers.ui.shop.AddToCartActivity
import com.swimming.pool.customers.ui.shop.ProductDetailActivity
import com.swimming.pool.customers.ui.wishlist.WishlistActivity
import com.swimming.pool.model.QuickActionModel

class ProductListAdapter (
    val context: Context,
    private val quickList: List<QuickActionModel>,
) :
    RecyclerView.Adapter<ProductListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.product_list_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = quickList[position]
        val url = model.image
        Glide.with(context).load(url).placeholder(R.drawable.pool).into(holder.productImage)
        holder.tvProductNameBuy.text = model.text

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ProductDetailActivity::class.java)
            intent.putExtra("product_image", model.image)
            intent.putExtra("product_name", model.text)
            context.startActivity(intent)
        }

        holder.btnAddToCart.setOnClickListener {
            val i = Intent(context, AddToCartActivity::class.java)
            context.startActivity(i)
        }
    }

    override fun getItemCount(): Int {
        return quickList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.imgProduct)
        val tvProductNameBuy: TextView = itemView.findViewById(R.id.tvProductName)
        val imgWishlist: ImageView = itemView.findViewById(R.id.imgWishlist)
        val btnAddToCart: TextView = itemView.findViewById(R.id.btnAddToCart)
    }
}