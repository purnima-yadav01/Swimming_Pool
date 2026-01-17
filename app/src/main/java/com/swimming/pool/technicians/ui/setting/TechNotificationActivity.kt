package com.swimming.pool.technicians.ui.setting

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityTechNotificationBinding
import com.swimming.pool.model.AllNotificationModel
import com.swimming.pool.technicians.ui.adapter.AllNotificationAdapter

class TechNotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTechNotificationBinding
    private lateinit var adapter: AllNotificationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityTechNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener { finish() }

        binding.notificationRv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adapter = AllNotificationAdapter(
            this,

            listOf(
                AllNotificationModel(R.drawable.notification, "Pool Issue"),
                (AllNotificationModel(R.drawable.pool, "Appointment Reminder")),
                (AllNotificationModel(R.drawable.camera, "Appointment Reminder")),
                (AllNotificationModel(R.drawable.ic_status_pending, "Appointment Reminder")),
                (AllNotificationModel(R.drawable.pool, "Appointment Reminder")),
                (AllNotificationModel(R.drawable.pool, "Appointment Reminder")),
                (AllNotificationModel(R.drawable.pool, "Appointment Reminder")),

                )
        )

        binding.notificationRv.adapter = adapter

        binding.tabAll.setOnClickListener {

            binding.tabAll.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabAlerts.setBackgroundResource(R.drawable.bg_tab_unselected)

            binding.tabAll.setTextColor(
                ContextCompat.getColor(this, R.color.white)
            )

            binding.tabAlerts.setTextColor(
                ContextCompat.getColor(this, R.color.black)
            )
        }

        binding.tabAlerts.setOnClickListener {

            binding.tabAlerts.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabAll.setBackgroundResource(R.drawable.bg_tab_unselected)

            binding.tabAlerts.setTextColor(
                ContextCompat.getColor(this, R.color.white)
            )
            binding.tabAll.setTextColor(
                ContextCompat.getColor(this, R.color.black)
            )
        }
    }
}