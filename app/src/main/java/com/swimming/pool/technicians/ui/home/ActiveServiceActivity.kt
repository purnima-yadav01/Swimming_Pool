package com.swimming.pool.technicians.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityActiveServiceBinding
import com.swimming.pool.model.ChecklistServiceModel
import com.swimming.pool.technicians.ui.adapter.ChecklistAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ActiveServiceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityActiveServiceBinding
    private var isCleaningLogExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityActiveServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.completeServiceBtn.setOnClickListener {
            val intent = Intent(this@ActiveServiceActivity, CompleteServiceActivity::class.java)
            startActivity(intent)
        }

        binding.layoutTestReading.setOnClickListener {
            val intent = Intent(this@ActiveServiceActivity, AddTestReadingActivity::class.java)
            startActivity(intent)
        }

        binding.layoutCleaningLog.setOnClickListener {
            toggleCleaningLog()
        }

        binding.serviceChecklistRv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.serviceChecklistRv.adapter = ChecklistAdapter(

            this, listOf(
                ChecklistServiceModel("Skimming"),
                ChecklistServiceModel("Vacuum"),
                ChecklistServiceModel("Chemical"),
                ChecklistServiceModel("Filter"),
            )
        )

        binding.serviceCheckRv.layoutManager =

            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.serviceCheckRv.adapter = ChecklistAdapter(

            this, listOf(
                ChecklistServiceModel("Skimming"),
                ChecklistServiceModel("Vacuum"),
                ChecklistServiceModel("Chemical"),
                ChecklistServiceModel("Filter"),
            )
        )

    }

    private fun toggleCleaningLog() {
        isCleaningLogExpanded = !isCleaningLogExpanded

        if (isCleaningLogExpanded) {
            binding.addCleaningLogConst.visibility = View.VISIBLE

        } else {
            binding.addCleaningLogConst.visibility = View.GONE

        }
    }

}