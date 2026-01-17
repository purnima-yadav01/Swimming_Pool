package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.CartItem

class CartAdapter(private val items: MutableList<CartItem>, private val onQuantityChange: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgProduct: ImageView = itemView.findViewById(R.id.imgProduct)
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        private val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        private val btnPlus: ImageView = itemView.findViewById(R.id.btnPlus)
        private val btnMinus: ImageView = itemView.findViewById(R.id.btnMinus)
        private val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)

        fun bind(cartItem: CartItem) {
            imgProduct.setImageResource(cartItem.product.imageRes)
            tvName.text = cartItem.product.name
            tvPrice.text = cartItem.product.price
            tvQuantity.text = cartItem.quantity.toString()

            btnPlus.setOnClickListener {
                cartItem.quantity++
                tvQuantity.text = cartItem.quantity.toString()
                onQuantityChange(cartItem)
            }

            btnMinus.setOnClickListener {
                if (cartItem.quantity > 1) {
                    cartItem.quantity--
                    tvQuantity.text = cartItem.quantity.toString()
                    onQuantityChange(cartItem)
                }
            }

            btnRemove.setOnClickListener {
                onRemove(cartItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun removeItem(cartItem: CartItem) {
        val index = items.indexOf(cartItem)
        if (index != -1) {
            items.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}