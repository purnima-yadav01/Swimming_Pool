package com.swimming.pool.technicians.ui.record

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityRecordDetailsBinding
import com.swimming.pool.model.ChecklistServiceModel
import com.swimming.pool.model.EquipmentModel
import com.swimming.pool.technicians.ui.adapter.ChecklistAdapter
import com.swimming.pool.technicians.ui.adapter.EquipmentAdapter

class RecordDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecordDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityRecordDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.serviceRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.serviceRecycler.adapter = ChecklistAdapter(

            this, listOf(
                ChecklistServiceModel("Skimming"),
                ChecklistServiceModel("Filter"),
                ChecklistServiceModel("Vacuum"),
                ChecklistServiceModel("Chemical"),
            )
        )

        binding.equipmentRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        binding.equipmentRecycler.adapter = EquipmentAdapter(
            this,

            listOf(
                EquipmentModel("Skimming", "Good"),
                EquipmentModel("Vacuum", "Clean"),
                EquipmentModel("Filter", "Normal"),

                )
        )
    }

}