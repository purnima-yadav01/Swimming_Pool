package com.swimming.pool.technicians.ui.setting

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityAlertNotificationSettingsBinding
import com.swimming.pool.model.CancelReasonModel
import com.swimming.pool.technicians.ui.adapter.AlertSettingsAdapter

class AlertNotificationSettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAlertNotificationSettingsBinding
    private lateinit var adapter: AlertSettingsAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAlertNotificationSettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.alertSettingsRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        val alertList = listOf(
            CancelReasonModel("Low Chlorine Alert"),
            CancelReasonModel("pH Imbalance Alert"),
            CancelReasonModel("Equipment Issue Alert"),
            CancelReasonModel("Low Chemical Alert")
        )

        // Adapter initialize
        adapter = AlertSettingsAdapter(this, alertList)

        // Adapter set
        binding.alertSettingsRecycler.adapter = adapter
    }
}