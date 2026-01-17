package com.swimming.pool.customers.ui.home

import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.NotificationActivity
import com.swimming.pool.R
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.adapters.PoolTypeListAdapter
import com.swimming.pool.customers.ui.setting.DirectSupportActivity
import com.swimming.pool.customers.ui.shop.ViewAllProductActivity
import com.swimming.pool.customers.ui.tasks.PoolStatusListBody
import com.swimming.pool.databinding.FragmentHomeBinding
import com.swimming.pool.model.PoolTypeModel
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.NotiCountViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.getValue

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private var userId = ""
    private var notificationId = ""
    private lateinit var tvPool: TextView
    private val notiCountViewModel: NotiCountViewModel by viewModels()
    private val poolStatusListModel: PoolStatusListModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(requireActivity()) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        val root: View = binding.root

        userId = SwimmingPool.encryptedPrefs.userId

        binding.ivBell.setOnClickListener {
            val intent = Intent(requireContext(), NotificationActivity::class.java)
            startActivity(intent)
        }

        binding.btnViewAllTasks.setOnClickListener {

            findNavController().navigate(R.id.action_navigation_home_to_navigation_tasks)
        }

        tvPool = binding.tvPool

        binding.tvViewHistory.setOnClickListener {
            val intent = Intent(requireContext(), PoolStatusActivity::class.java)
            startActivity(intent)
        }

        binding.btnWeather.setOnClickListener {
            val intent = Intent(requireContext(), WeatherActivity::class.java)
            startActivity(intent)
        }

        binding.scheduleLy.setOnClickListener {
            val intent = Intent(requireContext(), ScheduleActivity::class.java)
            startActivity(intent)
        }

        binding.testWaterLy.setOnClickListener {
            openStatusPopup()
        }

        binding.btnSelectPool.setOnClickListener {
            poolTypeDialog()
        }

      binding.bannerHelpLayout.setOnClickListener{
          val intent =  Intent(requireContext(), DirectSupportActivity::class.java)
          startActivity(intent)
      }

        binding.reOrderLy.setOnClickListener {
            val intent = Intent(requireContext(), ViewAllProductActivity::class.java)
            intent.putExtra("reorder", "Reorder")
            startActivity(intent)
        }

        poolStatusListApi()
        poolStatusListObserver()
        notificationCountApi()
        notificationCountObserver()

        /*   val textView: TextView = binding.textHome
           homeViewModel.text.observe(viewLifecycleOwner) {
               textView.text = it
           }*/

        return root

    }

    // notification count api
    private fun notificationCountApi() {
        notiCountViewModel.notificationCount(userId, notificationId)
    }

    private fun notificationCountObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                //Collect Progress Indicator
                launch {
                    notiCountViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                //Collect API Response
                launch {
                    notiCountViewModel.notiCountResponse.collect { response ->
                        response?.let {
                            val msg = it.message ?: getString(R.string.something_went_wrong)
                            val status = it.success
                            notiCountViewModel.clearNtifiCountResponse()
                            if (status == "true") {
                                binding.countNotification.text = it.count.toString()
                                //Toast.makeText(requireActivity(), msg, Toast.LENGTH_SHORT).show()
                            } else {
                                // Optional: handle API failure message
                                //Toast.makeText(requireActivity(), msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Collect Error Handling
                launch {
                   /* notiCountViewModel.errorResponse.collect { error ->
                        error?.let {
                            ErrorUtil.handlerGeneralError(requireActivity(), it)

                            // ✅ Clear after showing to prevent repeated errors
                            notiCountViewModel.clearCountErrorResponse()
                        }
                    }*/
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
                                binding.tvChlorineValue.text = "${response.latest?.chlorine} ppm"
                                binding.tvPHValue.text = response.latest?.ph
                                binding.tvAlkValue.text = "${response.latest?.alkalinity} ppm"
                                binding.tvLastTest.text =
                                    "Last tested: ${response.latest?.lastTested}"
                                val temperature = response.latest?.temperature?.toIntOrNull() ?: 0
                                val status = response.latest?.temperatureStatus ?: ""

                                binding.tvTmepreture.text = "$temperature°C"
                                binding.tvTmepretureStatus.text = status

                                when {
                                    temperature < 18 -> {
                                        // COOL
                                        binding.tempIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_cool
                                            )
                                        )
                                        binding.dropIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_cool
                                            )
                                        )

                                        binding.tvPoolPill.setBackgroundResource(R.drawable.add_to_card_bg)

                                    }

                                    temperature in 18..25 -> {
                                        // NORMAL
                                        binding.tempIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_normal
                                            )
                                        )
                                        binding.dropIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_normal
                                            )
                                        )
                                        binding.tvPoolPill.setBackgroundResource(R.drawable.green_btn_bg)
                                    }

                                    temperature in 26..35 -> {
                                        // WARM
                                        binding.tempIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_warm
                                            )
                                        )
                                        binding.dropIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_warm
                                            )
                                        )
                                        binding.tvPoolPill.setBackgroundResource(R.drawable.orange_btn_bg)
                                    }

                                    temperature >= 36 -> {
                                        // HIGH
                                        binding.tempIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_high
                                            )
                                        )
                                        binding.dropIcon.setColorFilter(
                                            ContextCompat.getColor(
                                                requireContext(), R.color.temp_high
                                            )
                                        )

                                        binding.tvPoolPill.setBackgroundResource(R.drawable.red_btn_bg)

                                    }
                                }

                              //  Toast.makeText(requireActivity(), msg, Toast.LENGTH_SHORT).show()
                            } else {
                              //  Toast.makeText(requireActivity(), msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                  /*  poolStatusListModel.errorResponse.collect { error ->
                        if (error != null) {
                            ErrorUtil.handlerGeneralError(requireContext(), error)
                        }
                    }*/
                }
            }
        }
    }

    // open status popup dialog
    private fun openStatusPopup() {

        val dialog = Dialog(requireContext())
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_status, null)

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
        val etWaterLevel = dialogView.findViewById<EditText>(R.id.etWaterLevel)
        val btnAdd = dialogView.findViewById<AppCompatButton>(R.id.btnAdd)
        val btnCalculate = dialogView.findViewById<AppCompatButton>(R.id.btnCalculate)
        val btnCancel = dialogView.findViewById<AppCompatButton>(R.id.btnCancel)

        //  Date Picker
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    val formattedDate = String.format("%04d/%02d/%02d", year, month + 1, day)
                    etDate.setText(formattedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Cancel Button
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnCalculate.setOnClickListener {
            val intent = Intent(requireContext(), CalculateChemicalActivity::class.java)
            startActivity(intent)
        }

        // Submit Button
        btnAdd.setOnClickListener {
            val date = etDate.text.toString().trim()
            val chlorine = etTaskChlorine.text.toString().trim()
            val ph = etTaskPh.text.toString().trim()
            val alkalinity = etTaskAlkalinity.text.toString().trim()
            val temperature = etTemperature.text.toString().trim()

            if (chlorine.isNotEmpty() && date.isNotEmpty()) {

                // addPoolStatusApi(chlorine, ph, alkalinity, date, temperature)
                dialog.dismiss()

            } else {
                Toast.makeText(
                    requireContext(), "Please enter Chlorine & Date", Toast.LENGTH_SHORT
                ).show()
            }
        }

        dialog.show()
    }

    // Pool Type dialog
    private fun poolTypeDialog() {

        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.pool_type_list_dialog)

        dialog.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }

        val rvPoolType = dialog.findViewById<RecyclerView>(R.id.rvPoolType)
        val closeImg = dialog.findViewById<ImageView>(R.id.closeImg)
        rvPoolType.layoutManager = LinearLayoutManager(requireContext())

        closeImg.setOnClickListener {
            dialog.dismiss()
        }

        val poolTypeList = mutableListOf(
            PoolTypeModel("In-Ground Pool"),
            PoolTypeModel("Above-Ground Pool"),
            PoolTypeModel("Indoor Pool"),
            PoolTypeModel("Outdoor Pool"),
            PoolTypeModel("Saltwater Pool")
        )

        val adapter = PoolTypeListAdapter(poolTypeList) { selectedItem ->

            // SELECTED VALUE SET HERE
            tvPool.text = selectedItem.name

            dialog.dismiss()
        }

        rvPoolType.adapter = adapter
        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}