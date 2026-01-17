package com.swimming.pool.technicians.ui.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityActiveIssueListBinding
import com.swimming.pool.model.TestHistoryModel
import com.swimming.pool.technicians.ui.adapter.ActiveIssueAdapter

class ActiveIssueListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityActiveIssueListBinding
    private lateinit var activeIssueAdapter: ActiveIssueAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityActiveIssueListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       binding.ivBack.setOnClickListener {
           finish()
       }

        binding.activeIssueRv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        activeIssueAdapter = ActiveIssueAdapter(

            this,
            listOf(
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
                TestHistoryModel(),
            )
        )

        binding.activeIssueRv.adapter = activeIssueAdapter
    }
}