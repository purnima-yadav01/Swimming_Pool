package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R
import com.swimming.pool.customers.ui.shop.AddToCartActivity
import com.swimming.pool.customers.ui.shop.ProductDetailActivity
import com.swimming.pool.model.RecommendedProductModel

class RecommendedAdapter(
    val context: Context,
    private var recommendedProductList: List<RecommendedProductModel>,
) : RecyclerView.Adapter<RecommendedAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.recommended_layout, parent, false)

        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = recommendedProductList[position]
        val url = model.image
        Glide.with(context).load(url).placeholder(R.drawable.pool).error(R.drawable.pool_product)
            .into(holder.productImage)
        holder.tvProductName.text = model.text

        holder.recommendedConst.setOnClickListener {
            val intent = Intent(context, ProductDetailActivity::class.java)
            intent.putExtra("product_name", model.text)
            intent.putExtra("product_image", model.image)
            context.startActivity(intent)
        }

        holder.btnAdd.setOnClickListener {
            val intent = Intent(context, AddToCartActivity::class.java)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return recommendedProductList.size
    }


    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val productImage: ImageView = itemView.findViewById(R.id.ivProduct)
        val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        val recommendedConst: ConstraintLayout = itemView.findViewById(R.id.recommendedConst)
        val btnAdd: Button = itemView.findViewById(R.id.btnAdd)

    }
}