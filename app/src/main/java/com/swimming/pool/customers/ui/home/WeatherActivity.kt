package com.swimming.pool.customers.ui.home

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.ViewGroup
import android.view.Window
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.PoolTypeListAdapter
import com.swimming.pool.databinding.ActivityWeatherBinding
import com.swimming.pool.model.PoolTypeModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WeatherActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWeatherBinding
    private lateinit var tvText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvText = binding.tvSelectDays

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnSelectDays.setOnClickListener {
            poolNameDialog()
        }

    }

    // pool name dialog
    private fun poolNameDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.pool_type_list_dialog)

        dialog.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }

        val rvPoolType = dialog.findViewById<RecyclerView>(R.id.rvPoolType)
        val closeImg = dialog.findViewById<ImageView>(R.id.closeImg)

        closeImg.setOnClickListener {
            dialog.dismiss()
        }

        rvPoolType.layoutManager = LinearLayoutManager(this)

        val poolTypeList = mutableListOf(
            PoolTypeModel("In-Ground Pool"),
            PoolTypeModel("Above-Ground Pool"),
            PoolTypeModel("Indoor Pool"),
            PoolTypeModel("Outdoor Pool"),
            PoolTypeModel("Saltwater Pool")
        )

        val adapter = PoolTypeListAdapter(poolTypeList) { selectedItem ->
            tvText.text = selectedItem.name
            dialog.dismiss()
        }

        rvPoolType.adapter = adapter
        dialog.show()
    }

}
