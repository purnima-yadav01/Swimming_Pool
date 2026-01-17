package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.customers.DashboardActivity
import com.swimming.pool.databinding.ActivityPaymentSuccessBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PaymentSuccessActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPaymentSuccessBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPaymentSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ivSuccess = findViewById<ImageView>(R.id.ivSuccess)

        val popAnim = AnimationUtils.loadAnimation(this, R.anim.scale_pop)
        ivSuccess.startAnimation(popAnim)

        binding.btnHome.setOnClickListener {
           val intent = Intent(this@PaymentSuccessActivity, DashboardActivity::class.java)
            startActivity(intent)
        }


    }
}