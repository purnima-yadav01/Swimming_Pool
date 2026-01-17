package com.swimming.pool.technicians.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityViewDetailsBinding
import com.swimming.pool.model.TestHistoryModel
import com.swimming.pool.technicians.ui.adapter.TestHistoryAdapter

class ViewDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityViewDetailsBinding
    private lateinit var testHistoryAdapter: TestHistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityViewDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.showMoreTv.setOnClickListener {
            val intent = Intent(this@ViewDetailsActivity, ViewTestHistoryActivity::class.java)
            startActivity(intent)

        }

        // RecyclerView setup
        binding.testHistoryRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        testHistoryAdapter = TestHistoryAdapter(

            this,

            listOf(
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),

            )
        )

        binding.testHistoryRecycler.adapter = testHistoryAdapter

        binding.card4.setOnClickListener {
            val intent = Intent(this@ViewDetailsActivity, ViewTestHistoryActivity::class.java)
            startActivity(intent)
        }

    }
}