package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.Review

class ReviewAdapter(private val reviews: List<Review>) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {
    inner class ReviewViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvReviewText: TextView = itemView.findViewById(R.id.tvReviewText)
        val tvReviewerName: TextView = itemView.findViewById(R.id.tvReviewerName)
        val ivProduct: ImageView = itemView.findViewById(R.id.ivProduct)
        val layoutImages: LinearLayout = itemView.findViewById(R.id.layoutImages)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.review_item, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]

        holder.tvRating.text = "${review.rating} ★"
        holder.tvDate.text = review.date
        holder.tvReviewText.text = review.reviewText
        holder.tvReviewerName.text = review.reviewerName
        holder.ivProduct.setImageResource(review.productImage)

        // Load review images
        holder.layoutImages.removeAllViews()
        for (imageRes in review.reviewImages) {
            val imageView = ImageView(holder.itemView.context).apply {
                layoutParams = LinearLayout.LayoutParams(80.dpToPx(context), 80.dpToPx(context)).apply {
                    setMargins(0, 0, 8.dpToPx(context), 0)
                }
                scaleType = ImageView.ScaleType.CENTER_CROP
                setImageResource(imageRes)
                setBackgroundResource(R.drawable.bg_image_border)
            }
            holder.layoutImages.addView(imageView)
        }
    }

    override fun getItemCount(): Int = reviews.size

    private fun Int.dpToPx(context: Context): Int =
        (this * context.resources.displayMetrics.density).toInt()
}
