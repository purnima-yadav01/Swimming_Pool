package com.swimming.pool.technicians.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityCompleteServiceBinding
import com.swimming.pool.technicians.HomeActivity

class CompleteServiceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCompleteServiceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCompleteServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        animateTextSlow(binding.tvMessage, "Successfully")

      binding.btnHome.setOnClickListener {
          val intent = Intent(this@CompleteServiceActivity, HomeActivity::class.java)
          startActivity(intent)
      }

    }

    private fun animateTextSlow(textView: TextView, text: String) {
        textView.text = ""
        var index = 0

        val handler = android.os.Handler(mainLooper)
        val delay: Long = 140

        val runnable = object : Runnable {
            override fun run() {
                if (index < text.length) {
                    textView.text = text.substring(0, index + 1)
                    index++
                    handler.postDelayed(this, delay)
                }
            }
        }

        handler.post(runnable)
    }
}