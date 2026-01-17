package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R
import com.swimming.pool.data.WishlistItem


class WishlistAdapter(
    private var items: List<WishlistItem>,
    private val onRemoveClicked: (WishlistItem) -> Unit,
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    inner class WishlistViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.imgProduct)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_wishlist, parent, false)
        return WishlistViewHolder(view)
    }

    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvPrice.text = "$${item.price}"
        if (item.imageUrl.toString().isNotEmpty()) {
            Glide.with(holder.itemView.context).load(item.imageUrl).placeholder(R.drawable.user)
                .into(holder.imgProduct)

        } else {

            holder.imgProduct.setImageResource(R.drawable.user)
        }

        holder.btnRemove.setOnClickListener { onRemoveClicked(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<WishlistItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
