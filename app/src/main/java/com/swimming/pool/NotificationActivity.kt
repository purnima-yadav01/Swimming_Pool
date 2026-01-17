package com.swimming.pool

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.adapters.NotificationAdapter
import com.swimming.pool.databinding.ActivityNotificationBinding
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.NotiCountViewModel
import com.swimming.pool.viewmodel.NotifiDeleteViewModel
import com.swimming.pool.viewmodel.NotificationResponse
import com.swimming.pool.viewmodel.NotificationViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class NotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotificationBinding
    private lateinit var adapter: NotificationAdapter
    private val progressDialog by lazy { CustomProgressDialog(this) }
    private val notificationViewModel: NotificationViewModel by viewModels()
    private val notificationDeleteViewModel: NotifiDeleteViewModel by viewModels()
    private val notificationCountViewModel: NotiCountViewModel by viewModels()
    private var notificationList: List<NotificationResponse.Datum> = emptyList()
    private var userId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Apply window insets safely
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userId = SwimmingPool.encryptedPrefs.userId

        setupUI()
        observeNotificationList()
        observeNotificationDelete()
        observeNotificationCount()

        // Load notifications initially
        fetchNotifications()
    }

    private fun setupUI() {
        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.ivDelete.setOnClickListener {
            val item = ""
            val value = 2
            showDeleteConfirmationDialog(item, value)
           // notificationItemDeleteApi(itemId)
        }

        adapter = NotificationAdapter(
            onViewClick = { item ->
                // Mark notification as read
                notificationCountApi(item.id.toString())
            },
            onDeleteClick = { item ->
                val value = 1
                showDeleteConfirmationDialog(item.id.toString(), value)
            }
        )

        binding.rvNotifications.layoutManager = LinearLayoutManager(this)
        binding.rvNotifications.adapter = adapter

    }

    // fetch notification list api
    private fun fetchNotifications() {
        notificationViewModel.notification(userId)
    }

    private fun observeNotificationList() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Loader
                launch {
                    notificationViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start(getString(R.string.please_wait))
                        else progressDialog.stop()
                    }
                }

                // API Response
                launch {
                    notificationViewModel.notificationResponse.collect { response ->
                        response?.let {
                            notificationViewModel.clearNotificationResponse()
                            val message = it.message ?: getString(R.string.something_went_wrong)
                            if (it.success == "true") {
                                notificationList = it.data ?: emptyList()
                                adapter.submitList(notificationList)

                                if (notificationList.isEmpty()) {
                                    Toast.makeText(this@NotificationActivity, "No notifications found", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                Toast.makeText(this@NotificationActivity, message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Error
                launch {
                    notificationViewModel.errorResponse.collect { error ->
                        error?.let {
                            ErrorUtil.handlerGeneralError(this@NotificationActivity, it)
                            notificationViewModel.clearErrorResponse()
                        }
                    }
                }
            }
        }
    }

    // Show Delete Confirmation

    /*private fun showDeleteConfirmationDialog(item: NotificationResponse.Datum) {
        AlertDialog.Builder(this)
            .setTitle("Delete Notification")
            .setMessage("Are you sure you want to delete this notification?")
            .setPositiveButton("Yes") { _, _ ->
                notificationItemDeleteApi(item.id.toString())
            }
            .setNegativeButton("Cancel", null)
            .show()
    }*/

    private fun showDeleteConfirmationDialog(item: String, value: Int) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_delete_confirmation, null)
        val dialog = AlertDialog.Builder(this, R.style.RoundedAlertDialog)
            .setView(dialogView)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)
        val btnDelete = dialogView.findViewById<Button>(R.id.btnDelete)

        val tvMessage = dialogView.findViewById<TextView>(R.id.tvMessage)

        if (value == 1){
            tvMessage.text = "Are you sure you want to delete this notification?"
        }else {
            tvMessage.text = "Are you sure you want to delete all notification?"
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnDelete.setOnClickListener {
            val itemId = item

            notificationItemDeleteApi(itemId)
            dialog.dismiss()

        }

        dialog.show()
    }

    private fun notificationItemDeleteApi(itemId: String) {
        notificationDeleteViewModel.notificationDelete(itemId, userId)
    }

    private fun observeNotificationDelete() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Loader
                launch {
                    notificationDeleteViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start(getString(R.string.please_wait))
                        else progressDialog.stop()
                    }
                }

                // API Response
                launch {
                    notificationDeleteViewModel.notiDeleteResponse.collect { response ->
                        response?.let {
                            notificationDeleteViewModel.clearDeleteErrorResponse()
                            val message = it.message ?: getString(R.string.something_went_wrong)

                            Toast.makeText(this@NotificationActivity, message, Toast.LENGTH_SHORT).show()

                            if (it.success == "true") {
                                fetchNotifications()
                            }
                        }
                    }
                }

                // Error
                launch {
                    notificationDeleteViewModel.errorResponse.collect { error ->
                        error?.let {
                            ErrorUtil.handlerGeneralError(this@NotificationActivity, it)
                            notificationDeleteViewModel.clearDeleteErrorResponse()
                        }
                    }
                }
            }
        }
    }

    // 🔹 Notification Count (Mark as Read)
    private fun notificationCountApi(notificationId: String) {
        notificationCountViewModel.notificationCount(userId, notificationId)
    }

    private fun observeNotificationCount() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Loader
                launch {
                    notificationCountViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start(getString(R.string.please_wait))
                        else progressDialog.stop()
                    }
                }

                // API Response
                launch {
                    notificationCountViewModel.notiCountResponse.collect { response ->
                        response?.let {
                            notificationCountViewModel.clearNtifiCountResponse()
                            val message = it.message ?: getString(R.string.something_went_wrong)
                            Toast.makeText(this@NotificationActivity, message, Toast.LENGTH_SHORT).show()

                            if (it.success == "true") {
                                // Refresh notifications list to reflect read status
                                fetchNotifications()
                            }
                        }
                    }
                }

                // Error
                launch {
                    notificationCountViewModel.errorResponse.collect { error ->
                        error?.let {
                            ErrorUtil.handlerGeneralError(this@NotificationActivity, it)
                            notificationCountViewModel.clearCountErrorResponse()
                        }
                    }
                }
            }
        }
    }
}