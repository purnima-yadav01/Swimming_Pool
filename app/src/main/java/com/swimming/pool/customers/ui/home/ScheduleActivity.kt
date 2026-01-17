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
import com.swimming.pool.customers.ui.adapters.PoolLocalClimateAdapter
import com.swimming.pool.customers.ui.adapters.PoolTypeListAdapter
import com.swimming.pool.customers.ui.adapters.PoolUsageAdapter
import com.swimming.pool.customers.ui.adapters.ScheduleAdapter
import com.swimming.pool.databinding.ActivityScheduleBinding
import com.swimming.pool.model.PoolTypeModel
import com.swimming.pool.model.ScheduleItemModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ScheduleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScheduleBinding
    private lateinit var adapter: ScheduleAdapter
    private lateinit var tvPoolType: TextView
    private lateinit var tvUsage: TextView
    private lateinit var tvClimate: TextView
    private val scheduleList = mutableListOf<ScheduleItemModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityScheduleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvPoolType = findViewById(R.id.tvPoolType)
        tvUsage = findViewById(R.id.tvUsage)
        tvClimate = findViewById(R.id.tvClimate)

        binding.ivBack.setOnClickListener {
            finish()
        }

        tvPoolType.setOnClickListener {
            poolTypeDialog()
        }

        binding.cardClimate.setOnClickListener {
            poolLocalClimateDialog()
        }

        binding.cardPoolType.setOnClickListener {
            poolTypeDialog()
        }

      binding.cardUsage.setOnClickListener {
          poolUsageDialog()
      }

        setupData()
        setupRecycler()

    }

    // Pool Type dialog
    private fun poolTypeDialog() {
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
        rvPoolType.layoutManager = LinearLayoutManager(this)

         closeImg.setOnClickListener {
             dialog.dismiss()
         }

        val poolTypeList = mutableListOf(
            PoolTypeModel("In-Ground Pool"),
            PoolTypeModel("Above-Ground Pool"),
            PoolTypeModel("Indoor Pool"),
            PoolTypeModel("Outdoor Pool"),
            PoolTypeModel("Saltwater Pool")
        )

        val adapter = PoolTypeListAdapter(poolTypeList) { selectedItem ->

            // SELECTED VALUE SET HERE
            tvPoolType.text = selectedItem.name

            dialog.dismiss()
        }

        rvPoolType.adapter = adapter
        dialog.show()
    }

// pool Usage dialog
    private fun poolUsageDialog() {

        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.pool_usage_dialog)

        dialog.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }

        val rvPoolType = dialog.findViewById<RecyclerView>(R.id.rvPoolType)
        val closeImg = dialog.findViewById<ImageView>(R.id.closeImg)
        rvPoolType.layoutManager = LinearLayoutManager(this)

        closeImg.setOnClickListener {
            dialog.dismiss()
        }

    val poolUsageList = mutableListOf(
        PoolTypeModel("Personal / Residential"),
        PoolTypeModel("Family Use"),
        PoolTypeModel("Commercial (Hotel / Resort)"),
        PoolTypeModel("Community Pool"),
        PoolTypeModel("Training / Sports"),
        PoolTypeModel("Occasional Use")
    )


    val adapter = PoolUsageAdapter(poolUsageList) { selectedItem ->

            // SELECTED VALUE SET HERE
            tvUsage.text = selectedItem.name

            dialog.dismiss()
        }

        rvPoolType.adapter = adapter
        dialog.show()
    }

    // pool climate dialog
    private fun poolLocalClimateDialog() {

        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.pool_local_climate_dialog)

        dialog.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }

        val rvPoolType = dialog.findViewById<RecyclerView>(R.id.rvPoolType)
        val closeImg = dialog.findViewById<ImageView>(R.id.closeImg)
        rvPoolType.layoutManager = LinearLayoutManager(this)

        closeImg.setOnClickListener {
            dialog.dismiss()
        }

        val localClimateList = mutableListOf(
            PoolTypeModel("Hot & Sunny"),
            PoolTypeModel("Moderate"),
            PoolTypeModel("Cold"),
            PoolTypeModel("Humid"),
            PoolTypeModel("Dry"),
            PoolTypeModel("Rainy / Monsoon")
        )

        val adapter = PoolLocalClimateAdapter(localClimateList) { selectedItem ->

            // SELECTED VALUE SET HERE
            tvClimate.text = selectedItem.name

            dialog.dismiss()
        }

        rvPoolType.adapter = adapter
        dialog.show()
    }

    private fun setupData() {
        scheduleList.add(ScheduleItemModel("Check and adjust pH", true))
        scheduleList.add(ScheduleItemModel("Check and adjust chlorine", true))
        scheduleList.add(ScheduleItemModel("Brush pool", true))
        scheduleList.add(ScheduleItemModel("Vacuum pool", true))
        scheduleList.add(ScheduleItemModel("Clean skimmer", true))
        scheduleList.add(ScheduleItemModel("Inspect pump", true))
    }

    private fun setupRecycler() {
        adapter = ScheduleAdapter(scheduleList)
        binding.recyclerSchedule.layoutManager = LinearLayoutManager(this)
        binding.recyclerSchedule.adapter = adapter
    }

    }
