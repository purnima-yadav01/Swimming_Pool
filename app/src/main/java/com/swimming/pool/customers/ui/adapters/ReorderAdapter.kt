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
import com.swimming.pool.model.ReorderProductModel

class ReorderAdapter(
    val context: Context,
    private val reOrderProductList: List<ReorderProductModel>,
) :
    RecyclerView.Adapter<ReorderAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_buy_again, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = reOrderProductList[position]
        val url = model.image
        Glide.with(context).load(url).placeholder(R.drawable.pool).into(holder.productImage)
        holder.tvProductNameBuy.text = model.text
        holder.subText.text = model.subText

        holder.btnAdd.setOnClickListener {
            val i = Intent(context, AddToCartActivity::class.java)
            context.startActivity(i)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ProductDetailActivity::class.java)
            intent.putExtra("product_name", model.text)
            intent.putExtra("product_image", model.image)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return reOrderProductList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.ivProductBuy)
        val tvProductNameBuy: TextView = itemView.findViewById(R.id.tvProductNameBuy)
        val subText: TextView = itemView.findViewById(R.id.tvLastOrdered)
        val btnAdd: TextView = itemView.findViewById(R.id.btnAdd)
    }
}