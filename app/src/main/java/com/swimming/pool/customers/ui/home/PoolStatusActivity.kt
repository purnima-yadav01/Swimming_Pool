package com.swimming.pool.customers.ui.home

import android.app.DatePickerDialog
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.charts.LineChart
import com.swimming.pool.R
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.adapters.PoolHistoryAdapter
import com.swimming.pool.customers.ui.tasks.PoolStatusListBody
import com.swimming.pool.data.ChartUtils
import com.swimming.pool.databinding.ActivityPoolStatusBinding
import com.swimming.pool.utils.ErrorUtil
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.getValue

@AndroidEntryPoint
class PoolStatusActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPoolStatusBinding
    private lateinit var recyclerView: RecyclerView
    private var userId = ""
    private lateinit var adapter: PoolHistoryAdapter
    private val addPoolStatusModel: AddPoolStatusModel by viewModels()
    private val poolStatusListModel: PoolStatusListModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPoolStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userId = SwimmingPool.encryptedPrefs.userId
        setupRecyclerView()

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnAddStatus.setOnClickListener {
            openStatusPopup()
        }

        addPoolStatusObserver()

        poolStatusListObserver()

        // Call API to load list
        poolStatusListApi()

        recyclerView = findViewById(R.id.rvPoolHistory)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = PoolHistoryAdapter()
        recyclerView.adapter = adapter

        val lineChart = findViewById<LineChart>(R.id.lineChart)

        // Static demo data
        val chlorineLevels = listOf(3.0f, 3.5f, 2.8f, 3.2f, 3.7f, 3.1f, 3.6f)
        val phLevels = listOf(7.2f, 7.4f, 7.1f, 7.3f, 7.5f, 7.2f, 7.4f)
        val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

        //Call chart setup from utility
        ChartUtils.setupPoolStatusChart(this, lineChart, chlorineLevels, phLevels, days)
    }

    private fun setupRecyclerView() {

        adapter = PoolHistoryAdapter()
        binding.rvPoolHistory.layoutManager = LinearLayoutManager(this)
        binding.rvPoolHistory.adapter = adapter

    }

    private fun openStatusPopup() {
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_status, null)

        dialog.setContentView(dialogView)

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.92).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        // Views
        val etDate = dialogView.findViewById<EditText>(R.id.etTaskDate)
        val etTaskChlorine = dialogView.findViewById<EditText>(R.id.etTaskChlorine)
        val etTaskPh = dialogView.findViewById<EditText>(R.id.etTaskPh)
        val etTaskAlkalinity = dialogView.findViewById<EditText>(R.id.etTaskAlkalinity)
        val etTemperature = dialogView.findViewById<EditText>(R.id.etTemperature)
        val btnAdd = dialogView.findViewById<Button>(R.id.btnAdd)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        // ✅ Date Picker
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val formattedDate = String.format("%04d/%02d/%02d", year, month + 1, day)
                    etDate.setText(formattedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnAdd.setOnClickListener {
            val date = etDate.text.toString().trim()
            val chlorine = etTaskChlorine.text.toString().trim()
            val ph = etTaskPh.text.toString().trim()
            val alkalinity = etTaskAlkalinity.text.toString().trim()
            val temperature = etTemperature.text.toString().trim()

            if (chlorine.isNotEmpty() && date.isNotEmpty()) {

                addPoolStatusApi(chlorine, ph, alkalinity, date, temperature)
                dialog.dismiss()

            } else {
                Toast.makeText(
                    this, "Please enter Chlorine & Date", Toast.LENGTH_SHORT
                ).show()
            }
        }

        dialog.show()
    }

    //add pool status api
    private fun addPoolStatusApi(
        chlorine: String,
        ph: String,
        alkalinity: String,
        date: String,
        temperature: String,
    ) {
        val addPoolStatusBody = AddPoolStatusBody(
            userId = userId,
            chlorine = chlorine,
            ph = ph,
            alkalinity = alkalinity,
            date = date,
            temperature = temperature
        )

        addPoolStatusModel.addPoolStatus(addPoolStatusBody)
    }

    private fun addPoolStatusObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Collect Progress Indicator in a separate coroutine
                launch {
                    addPoolStatusModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    addPoolStatusModel.addPoolStatusResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success
                            if (status == "true") {
                                Toast.makeText(this@PoolStatusActivity, msg, Toast.LENGTH_SHORT)
                                    .show()
                            } else {
                                Toast.makeText(this@PoolStatusActivity, msg, Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    addPoolStatusModel.errorResponse.collect { error ->
                        if (error != null && !isFinishing && !isDestroyed) {
                            ErrorUtil.handlerGeneralError(this@PoolStatusActivity, error)
                        }
                    }
                }
            }
        }
    }

    // pool status list api
    private fun poolStatusListApi() {
        val poolStatusListBody = PoolStatusListBody(userId = userId)
        poolStatusListModel.poolStatusList(poolStatusListBody)
    }

    private fun poolStatusListObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Collect Progress Indicator in a separate coroutine
                launch {
                    poolStatusListModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    poolStatusListModel.poolStatusListResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success
                            if (status == true) {

                                val list = response.data ?: emptyList()

                                // 1) Update RecyclerView

                                adapter.updateList(list)
                                Toast.makeText(this@PoolStatusActivity, msg, Toast.LENGTH_SHORT)
                                    .show()
                            } else {
                                Toast.makeText(this@PoolStatusActivity, msg, Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    poolStatusListModel.errorResponse.collect { error ->
                        if (error != null && !isFinishing && !isDestroyed) {
                            ErrorUtil.handlerGeneralError(this@PoolStatusActivity, error)
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        poolStatusListApi()
    }
}
