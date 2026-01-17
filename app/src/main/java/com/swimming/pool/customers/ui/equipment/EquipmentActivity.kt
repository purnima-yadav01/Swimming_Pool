package com.swimming.pool.customers.ui.equipment

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.EquipmentAdapter
import com.swimming.pool.data.Equipment
import com.swimming.pool.databinding.ActivityEquipmentBinding
import java.util.Calendar


class EquipmentActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEquipmentBinding
    private lateinit var viewModel: EquipmentViewModel
    private lateinit var adapter: EquipmentAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEquipmentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ViewModel + Adapter setup
        viewModel = ViewModelProvider(this)[EquipmentViewModel::class.java]
        adapter = EquipmentAdapter(emptyList())
        binding.rvEquipment.layoutManager = LinearLayoutManager(this)
        binding.rvEquipment.adapter = adapter

        // Observe data
        viewModel.equipmentList.observe(this) { list ->
            adapter.submitList(list)
        }

        binding.btnAddEquipment.setOnClickListener {
            showAddEquipmentDialog()
        }

       binding.ivBack.setOnClickListener {
           finish()
       }

    }

    // add equipment dialog
    private fun showAddEquipmentDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_equipment, null)
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val etName = dialogView.findViewById<EditText>(R.id.etEquipmentName)
        val etInstallDate = dialogView.findViewById<EditText>(R.id.etInstallDate)
        val etMaintenance = dialogView.findViewById<EditText>(R.id.etLastMaintenance)
        val etWarranty = dialogView.findViewById<EditText>(R.id.etWarranty)
        val btnAdd = dialogView.findViewById<Button>(R.id.btnAdd)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.92).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        // Date pickers
        etInstallDate.setOnClickListener { showDatePicker { etInstallDate.setText(it) } }
        etMaintenance.setOnClickListener { showDatePicker { etMaintenance.setText(it) } }
        etWarranty.setOnClickListener { showDatePicker { etWarranty.setText(it) } }

        btnAdd.setOnClickListener {
            val name = etName.text.toString().trim()
            val install = etInstallDate.text.toString().trim()
            val maintenance = etMaintenance.text.toString().trim()
            val warranty = etWarranty.text.toString().trim()

            if (name.isNotEmpty()) {
                viewModel.addEquipment(Equipment(name, install, maintenance, warranty))
                dialog.dismiss()
            } else {
                Toast.makeText(this, "Enter Equipment Name", Toast.LENGTH_SHORT).show()
            }

            /*if (name.isNotEmpty()) {
                Toast.makeText(this, "Added: $name", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Enter Equipment Name", Toast.LENGTH_SHORT).show()
            }*/

        }

        btnCancel.setOnClickListener { dialog.dismiss() }
        dialog.show()

    }

    // show date picker
    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val cal = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, y, m, d -> onDateSelected(String.format("%02d/%02d/%04d", d, m + 1, y)) },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()

    }
}