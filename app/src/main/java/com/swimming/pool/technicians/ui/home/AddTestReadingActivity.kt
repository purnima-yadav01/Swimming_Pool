package com.swimming.pool.technicians.ui.home

import android.os.Bundle
import android.widget.SeekBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityAddTestReadingBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddTestReadingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddTestReadingBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAddTestReadingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setCurrentDateTime()

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.seekChlorine.setOnSeekBarChangeListener(simpleListener {
            val value = it / 10f
            binding.statusChlorine.text = "$value ppm"
        })

        binding.seekPh.setOnSeekBarChangeListener(simpleListener {
            val value = it / 10f
            binding.statusPh.text = value.toString()
        })

        binding.seekAlk.setOnSeekBarChangeListener(simpleListener {
            binding.statusAlk.text = "$it ppm"
        })

    }

    fun simpleListener(update: (Int) -> Unit) = object : SeekBar.OnSeekBarChangeListener {
        override fun onProgressChanged(sb: SeekBar?, p: Int, f: Boolean) {
            update(p)
        }

        override fun onStartTrackingTouch(sb: SeekBar?) {}
        override fun onStopTrackingTouch(sb: SeekBar?) {}

    }

    private fun setCurrentDateTime() {
        val sdf = SimpleDateFormat("dd MMM yyyy | hh:mm a", Locale.getDefault())
        val currentDate = sdf.format(Date())
        binding.tvDate.text = "📅 $currentDate"
    }

}