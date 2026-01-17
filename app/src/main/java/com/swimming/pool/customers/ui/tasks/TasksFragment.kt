package com.swimming.pool.customers.ui.tasks

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.tabs.TabLayoutMediator
import com.swimming.pool.R
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.adapters.TasksPagerAdapter
import com.swimming.pool.databinding.FragmentTasksBinding
import com.swimming.pool.utils.ErrorUtil
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.getValue

@AndroidEntryPoint
class TasksFragment : Fragment() {
    private var _binding: FragmentTasksBinding? = null
    private val binding get() = _binding!!
    private var userId: String = ""
    private val addTaskViewModel: AddTaskViewModel by viewModels()
    private val taskListViewModel: TaskListViewModel by viewModels()
    private val sharedViewModel: TasksSharedViewModel by activityViewModels()
    private val deleteViewModel: DeleteTaskViewModel by viewModels()
    private val updateTaskViewModel: UpdateTaskViewModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(requireActivity()) }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTasksBinding.inflate(inflater, container, false)

        userId = SwimmingPool.encryptedPrefs.userId

        addTaskObserver()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ViewPager setup
        val pagerAdapter = TasksPagerAdapter(this)
        binding.viewPager2.adapter = pagerAdapter

        // TabLayout setup
        TabLayoutMediator(binding.tabLayout, binding.viewPager2) { tab, position ->
            tab.text = when (position) {
                0 -> "All"
                1 -> "Today"
                else -> "Upcoming"
            }
        }.attach()

        fetchTaskList(userId)
        taskListObserver()

        observeSharedEvents()

        observeDeleteApi()

        updateTaskObserve()

        binding.btnAddTasks.setOnClickListener {
            openTaskPopup()
        }
    }

    // add task dialog
    private fun openTaskPopup() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_task, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        val etTitle = dialogView.findViewById<EditText>(R.id.etTaskTitle)
        val etDate = dialogView.findViewById<EditText>(R.id.etTaskDate)
        val btnAdd = dialogView.findViewById<Button>(R.id.btnAdd)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.92).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    // Format as yyyy/MM/dd
                    etDate.setText(String.format("%04d/%02d/%02d", year, month + 1, day))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnAdd.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val date = etDate.text.toString().trim()

            when {
                title.isEmpty() -> {
                    Toast.makeText(requireActivity(), "Please enter title", Toast.LENGTH_SHORT).show()
                }
                date.isEmpty() -> {
                    Toast.makeText(requireActivity(), "Please enter date", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    addTaskApi(userId, title, date)
                    dialog.dismiss()
                }
            }
        }

        dialog.show()

    }

    // add task  API call
    private fun addTaskApi(userId: String, title: String, date: String) {
        addTaskViewModel.addTask(userId, title, date)
    }

    private fun addTaskObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    addTaskViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start(getString(R.string.please_wait))
                        else progressDialog.stop()
                    }
                }

                launch {
                    addTaskViewModel.addTaskResponse.collect { response ->
                        if (response != null) {
                            Toast.makeText(requireActivity(), response.message, Toast.LENGTH_SHORT).show()
                            if (response.success == "true") {
                                fetchTaskList(userId) // refresh after adding
                            }
                        }
                    }
                }

                launch {
                    addTaskViewModel.errorResponse.collect { error ->
                        if (error != null) ErrorUtil.handlerGeneralError(requireActivity(), error)
                    }
                }
            }
        }
    }

    // Fetch task list api
    private fun fetchTaskList(userId: String) {
        taskListViewModel.taskList(userId)
    }

    private fun taskListObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    taskListViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start(getString(R.string.please_wait))
                        else progressDialog.stop()
                    }
                }

                launch {
                    taskListViewModel.taskListResponse.collect { response ->
                        if (response != null && response.success == true) {

                            sharedViewModel.setTasks(
                                response.allTasks ?: emptyList(),
                                response.todayTasks ?: emptyList(),
                                response.upcomingTasks ?: emptyList()
                            )
                        }
                    }
                }

                launch {
                    taskListViewModel.errorResponse.collect { error ->
                        if (error != null) {
                            progressDialog.stop()
                            ErrorUtil.handlerGeneralError(requireActivity(), error)
                        }
                    }
                }
            }
        }
    }

    // Observe shared viewmodel events coming from adapter/base fragments
    private fun observeSharedEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // delete event
                launch {
                    sharedViewModel.deleteTaskId.collect { id ->
                        if (!id.isNullOrBlank()) {
                            showDeleteConfirmation(id)
                            sharedViewModel.clearDeleteSignal()
                        }
                    }
                }
                // edit event
                launch {
                    sharedViewModel.editTaskData.collect { data ->
                        if (data != null) {
                            showEditTaskPopup(data.id, data.title, data.date)
                            sharedViewModel.clearEditSignal()
                        }
                    }
                }
            }
        }
    }

    fun showDeleteConfirmation(taskId: String) {
        Log.w("deleteTask", "deleteTask          $taskId")
        if (taskId.isBlank() || taskId == "null") {
            Toast.makeText(requireContext(), "Invalid task id", Toast.LENGTH_SHORT).show()
            return
        }

        val dialogView = layoutInflater.inflate(R.layout.dialog_delete_confirmation, null)
        val dialog = AlertDialog.Builder(requireContext(), R.style.RoundedAlertDialog)
            .setView(dialogView)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val tvTitle = dialogView.findViewById<TextView>(R.id.tvTitle)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)
        val btnDelete = dialogView.findViewById<Button>(R.id.btnDelete)
        val tvMessage = dialogView.findViewById<TextView>(R.id.tvMessage)

        tvTitle.text = "Delete Task"
        tvMessage.text = "Are you sure you want to delete this task?"

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnDelete.setOnClickListener {
            deleteViewModel.deleteTask(taskId)
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun observeDeleteApi() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    deleteViewModel.progress.collect { isLoading ->
                        if (isLoading) progressDialog.start("Deleting...")
                        else progressDialog.stop()
                    }
                }

                launch {
                    deleteViewModel.deleteResponse.collect { response ->

                        if (response != null && response.success == "true") {
                            Toast.makeText(requireContext(), response.message, Toast.LENGTH_SHORT).show()

                            fetchTaskList(userId)   // <---- refresh list
                        }
                    }
                }

                launch {
                    deleteViewModel.errorResponse.collect { error ->
                        if (error != null) {
                            ErrorUtil.handlerGeneralError(requireActivity(), error)
                        }
                    }
                }
            }
        }
    }

    fun showEditTaskPopup(taskId: String, oldTitle: String, oldDate: String) {

        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_task, null)

        val etName = dialogView.findViewById<EditText>(R.id.etTaskTitle)
        val etDate = dialogView.findViewById<EditText>(R.id.etTaskDate)
        val btnUpdate = dialogView.findViewById<Button>(R.id.btnUpdate)
        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        // Set existing values
        etName.setText(oldTitle)
        etDate.setText(oldDate)

        val dialog = AlertDialog.Builder(requireContext(), R.style.RoundedAlertDialog)
            .setView(dialogView)
            .create()

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // Date picker
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    etDate.setText(String.format("%04d/%02d/%02d", year, month + 1, day))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnUpdate.setOnClickListener {
            val newTitle = etName.text.toString().trim()
            val newDate = etDate.text.toString().trim()

            if (newTitle.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newDate.isEmpty()) {
                Toast.makeText(requireContext(), "Please select date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            updateTaskApi(taskId, newTitle, newDate)
            dialog.dismiss()
        }

        dialog.show()
    }

    // update task api
    private fun updateTaskApi(taskId: String, title: String, date: String) {
        updateTaskViewModel.updateTask(taskId, title, date)
    }

    private fun updateTaskObserve() {

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    updateTaskViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) progressDialog.start("Updating task...")
                        else progressDialog.stop()
                    }
                }

                launch {
                    updateTaskViewModel.updateTaskResponse.collect { response ->
                        if (response != null && response.success == "true") {
                            Toast.makeText(requireContext(), response.message, Toast.LENGTH_SHORT).show()

                            // Refresh list after update
                            fetchTaskList(userId)
                        }
                    }
                }

                launch {
                    updateTaskViewModel.errorResponse.collect { error ->
                        if (error != null) ErrorUtil.handlerGeneralError(requireActivity(), error)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}