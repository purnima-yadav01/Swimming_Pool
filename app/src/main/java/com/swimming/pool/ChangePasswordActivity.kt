package com.swimming.pool

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.setting.ChangePassViewModel
import com.swimming.pool.customers.ui.setting.ChangePasswordBody
import com.swimming.pool.databinding.ActivityChangePasswordBinding
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.ResetPassViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue


@AndroidEntryPoint
class ChangePasswordActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChangePasswordBinding
    private var newPassword = ""
    private var oldPassword = ""
    private var userId = ""
    private var passwordId: Int = -1
    private val changePassViewModel: ChangePassViewModel by viewModels()

    private val resetPassViewModel: ResetPassViewModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityChangePasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        passwordId = intent.getIntExtra("id", -1)

        if (passwordId == -1){
            binding.tvHeader.text = "Change Password"
            binding.etOldPassword.visibility = View.VISIBLE
        }else {
            binding.tvHeader.text = "Create New Password"
            binding.etOldPassword.visibility = View.GONE
        }

        userId = SwimmingPool.encryptedPrefs.userId

        binding.backImg.setOnClickListener {
            finish()
        }

        updateProfileObserver()

        resetPasswordObserver()

        binding.btnSubmit.setOnClickListener {
            if (passwordId == -1){
                if (validation()) {
                    updateApi()
                }
            }else {
                if (validations()) {
                    resetPasswordApi()
                }
            }
        }

    }

    private fun validation(): Boolean {
        val oldPassword = binding.etOldPassword.text.toString().trim()
        val newPassword = binding.etNewPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()
        return when {
            oldPassword.isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_old_password), Toast.LENGTH_SHORT).show()
                false
            }
            newPassword.isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_new_password), Toast.LENGTH_SHORT).show()
                false
            }
            confirmPassword.isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_confirm_password), Toast.LENGTH_SHORT).show()
                false
            }
            newPassword != confirmPassword -> {
                Toast.makeText(this, getString(R.string.password_not_match), Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }

    private fun validations(): Boolean {
        val newPassword = binding.etNewPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()

        return when {
            newPassword.isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_new_password), Toast.LENGTH_SHORT).show()
                false
            }
            confirmPassword.isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_confirm_password), Toast.LENGTH_SHORT).show()
                false
            }
            newPassword != confirmPassword -> {
                Toast.makeText(this, getString(R.string.password_not_match), Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }

    private fun updateApi() {
        oldPassword = binding.etOldPassword.text.toString()
        newPassword = binding.etNewPassword.text.toString()

        val changePasswordBody = ChangePasswordBody( userId = userId, oldPassword = oldPassword, newPassword = newPassword)
        changePassViewModel.changePass(changePasswordBody)
    }

    private fun updateProfileObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Collect Progress Indicator in a separate coroutine
                launch {
                    changePassViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    changePassViewModel.changePassResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success

                            if (status == "true") {
                                Toast.makeText(this@ChangePasswordActivity, msg, Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(this@ChangePasswordActivity, msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    changePassViewModel.errorResponse.collect { error ->
                        if (error != null) {
                            ErrorUtil.handlerGeneralError(this@ChangePasswordActivity, error)
                        }
                    }
                }
            }
        }
    }


    private fun resetPasswordApi() {
        newPassword = binding.etNewPassword.text.toString()

        resetPassViewModel.resetPass(userId,newPassword)
    }

    private fun resetPasswordObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Collect Progress Indicator in a separate coroutine
                launch {
                    resetPassViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    resetPassViewModel.resetPassResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success

                            if (status == "true") {
                                Toast.makeText(this@ChangePasswordActivity, msg, Toast.LENGTH_SHORT).show()

                                val intent = Intent(this@ChangePasswordActivity, LoginActivity::class.java)
                                startActivity(intent)
                                finish()

                            } else {
                                Toast.makeText(this@ChangePasswordActivity, msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    resetPassViewModel.errorResponse.collect { error ->
                        if (error != null) {
                            ErrorUtil.handlerGeneralError(this@ChangePasswordActivity, error)
                        }
                    }
                }
            }
        }
    }
}
