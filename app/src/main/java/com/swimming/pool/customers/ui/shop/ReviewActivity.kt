package com.swimming.pool.customers.ui.shop

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.ReviewAdapter
import com.swimming.pool.data.Review
import com.swimming.pool.databinding.ActivityReviewBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReviewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReviewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityReviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //setContentView(R.layout.activity_review)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.tvAverageRating.text = HtmlCompat.fromHtml(
            "<font color='#000000'>3</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        binding.tvRating5.text = HtmlCompat.fromHtml(
            "<font color='#000000'>5</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        binding.tvRating4.text = HtmlCompat.fromHtml(
            "<font color='#000000'>4</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        binding.tvRating3.text = HtmlCompat.fromHtml(
            "<font color='#000000'>3</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        binding.tvRating2.text = HtmlCompat.fromHtml(
            "<font color='#000000'>2</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        binding.tvRating1.text = HtmlCompat.fromHtml(
            "<font color='#000000'>1</font> <font color='#0E9F6E'>★</font>",
            HtmlCompat.FROM_HTML_MODE_LEGACY
        )

        val reviews = listOf(
            Review(
                rating = 4,
                date = "10 days ago",
                reviewText = "This product is good",
                reviewerName = "Purnima Yadav",
                productImage = R.drawable.pool_product,
                reviewImages = listOf(R.drawable.pool_product, R.drawable.pool_product, R.drawable.pool_product)
            ),

            Review(
                rating = 5,
                date = "20 days ago",
                reviewText = "Amazing quality and fast delivery",
                reviewerName = "John Doe",
                productImage = R.drawable.pool_product2,
                reviewImages = listOf(R.drawable.pool_product2)
            ),

            Review(

                rating = 3,
                date = "5 days ago",
                reviewText = "Decent product, but packaging could be better.",
                reviewerName = "Neha Sharma",
                productImage = R.drawable.poolalgaecide,
                reviewImages = listOf(R.drawable.poolalgaecide)
            ),

            Review(
                rating = 2,
                date = "15 days ago",
                reviewText = "Not satisfied with the quality. Expected more for the price.",
                reviewerName = "Vikas Yadav",
                productImage = R.drawable.poolcleaner,
                reviewImages = listOf(R.drawable.poolcleaner, R.drawable.poolcleaner)
            ),

            Review(
                rating = 5,
                date = "1 month ago",
                reviewText = "The pool filter is amazing — water looks crystal clear after one cycle!",
                reviewerName = "Priya Mehta",
                productImage = R.drawable.poolfilter,
                reviewImages = listOf(R.drawable.poolfilter, R.drawable.poolfilter)
            ),

            Review(
                rating = 4,
                date = "18 days ago",
                reviewText = "LED pool light gives a beautiful glow. Easy to install and energy-efficient.",
                reviewerName = "Karan Singh",
                productImage = R.drawable.poolledlight,
                reviewImages = listOf(R.drawable.poolledlight)
            ),

            Review(
                rating = 3,
                date = "8 days ago",
                reviewText = "Average performance, but delivery was fast.",
                reviewerName = "Anjali Gupta",
                productImage = R.drawable.poollounger,
                reviewImages = listOf(R.drawable.poollounger, R.drawable.poollounger)
            ),

            Review(
                rating = 5,
                date = "2 months ago",
                reviewText = "Pool pump is powerful and quiet. Keeps the circulation perfect all day.",
                reviewerName = "Rahul Verma",
                productImage = R.drawable.poolpump,
                reviewImages = listOf(R.drawable.poolpump, R.drawable.poolpump, R.drawable.poolpump)
            )

        )

        binding.rvReview.layoutManager = LinearLayoutManager(this)
        binding.rvReview.adapter = ReviewAdapter(reviews)
    }
}