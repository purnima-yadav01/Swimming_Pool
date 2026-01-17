package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R
import com.swimming.pool.customers.ui.shop.ViewAllProductActivity
import com.swimming.pool.model.CategoryModel

class CategoryAdapter(
    val context: Context,
    private val quickList: List<CategoryModel>
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    private var displayedList: List<CategoryModel> =
        if (quickList.size > 3) quickList.subList(0, 3) else quickList
    private var expanded = false

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.shop_by_category, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = displayedList[position]
        val url = model.image
        Glide.with(context).load(url).placeholder(R.drawable.pool).into(holder.productImage)
        holder.tvProductNameBuy.text = model.text

        holder.categoryConst.setOnClickListener {
            val intent = Intent(context, ViewAllProductActivity::class.java)
            intent.putExtra("reorder", model.text)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = displayedList.size

    fun toggleShowMore() {
        expanded = !expanded
        displayedList = if (expanded) quickList else if (quickList.size > 3) quickList.subList(0, 3) else quickList
        notifyDataSetChanged()
    }

    fun isExpanded(): Boolean = expanded

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.ivProductBuy)
        val tvProductNameBuy: TextView = itemView.findViewById(R.id.tvProductName)
        val categoryConst: ConstraintLayout = itemView.findViewById(R.id.categoryConst)
    }
}
