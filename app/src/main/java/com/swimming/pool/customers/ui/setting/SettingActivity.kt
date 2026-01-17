package com.swimming.pool.customers.ui.setting

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.ChangePasswordActivity
import com.swimming.pool.R
import com.swimming.pool.customers.ui.servicehistory.ServiceHistoryActivity
import com.swimming.pool.databinding.ActivitySettingBinding
import com.swimming.pool.technicians.ui.setting.AlertNotificationSettingsActivity
import com.swimming.pool.technicians.ui.setting.TechNotificationActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySettingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.cardChangePass.setOnClickListener {
             val intent = Intent(this, ChangePasswordActivity::class.java)
             startActivity(intent)
        }

        binding.cardServiceHistory.setOnClickListener {
           val intent = Intent(this, ServiceHistoryActivity::class.java)
           startActivity(intent)
        }

        binding.cardCommunity.setOnClickListener {
            val intent = Intent(this, CommunityActivity::class.java)
            startActivity(intent)
        }

        binding.cardDirectSupport.setOnClickListener {
            val intent = Intent(this, DirectSupportActivity::class.java)
            startActivity(intent)
        }

        binding.cardAlerts.setOnClickListener {
            val intent = Intent(this@SettingActivity, AlertNotificationSettingsActivity::class.java)
            startActivity(intent)
        }

        binding.cardNotification.setOnClickListener {
            val intent = Intent(this, TechNotificationActivity::class.java)
            startActivity(intent)
        }

    }
}
