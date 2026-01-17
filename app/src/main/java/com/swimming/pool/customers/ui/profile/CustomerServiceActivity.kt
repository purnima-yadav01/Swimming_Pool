package com.swimming.pool.customers.ui.profile

import android.app.AlertDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityCustomerServiceBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CustomerServiceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCustomerServiceBinding

    private val poolTypes = listOf("Residential Pool", "Commercial Pool", "Rooftop Pool")
    private val issueTypes = listOf("Chemical Issue", "Equipment Malfunction", "Maintenance Question")
    private val priorities = listOf("Low", "Medium", "High")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityCustomerServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.poolTypeConst.setOnClickListener {
            showSelectionDialog("Select Pool", poolTypes) { selected ->
                binding.tvPoolType.text = selected
            }
        }

        binding.poolIssueConst.setOnClickListener {
            showSelectionDialog("Select Issue Type", issueTypes) { selected ->
                binding.tvPoolIssue.text = selected
            }
        }

        binding.poolPriorityConst.setOnClickListener {
            showSelectionDialog("Select Priority", priorities) { selected ->
                binding.tvPoolPriority.text = selected
            }
        }
    }

    // Generic function to show selection dialog
    private fun showSelectionDialog(title: String, items: List<String>, onSelect: (String) -> Unit) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(title)
        builder.setItems(items.toTypedArray()) { dialog, which ->
            onSelect(items[which])
            dialog.dismiss()
        }

        builder.show()
    }
}
