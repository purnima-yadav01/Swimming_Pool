package com.swimming.pool

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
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
import com.swimming.pool.databinding.ActivityForgetBinding
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.ForgetPassViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class ForgetActivity : AppCompatActivity() {
    private lateinit var binding: ActivityForgetBinding
    private var userId = ""
    private val forgetPassViewModel: ForgetPassViewModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityForgetBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userId = SwimmingPool.encryptedPrefs.userId

      binding.ivBack.setOnClickListener {
          finish()
      }

        binding.loginText.setOnClickListener {
            validation()
        }

        forgetObserver()

    }

    private fun validation() {
        val email = binding.etEmail.text.toString().trim()

        if (email.isEmpty()) {
            Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
        } else {
            forgetApi(email)
        }
    }

    // forgot password api
    private fun forgetApi(email: String) {
        forgetPassViewModel.forgetPass(email)
    }

    private fun forgetObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    forgetPassViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                launch {
                    forgetPassViewModel.forgetPassResponse.collect { response ->
                        response?.let {
                            val msg = it.message ?: getString(R.string.something_went_wrong)
                            val status = it.success
                            val id = it.id

                            if (status == "true") {
                                Toast.makeText(this@ForgetActivity, msg, Toast.LENGTH_SHORT).show()

                                // Clear response immediately to prevent re-trigger on return
                                forgetPassViewModel.clearForgetResponse()

                                //  Navigate safely
                                startActivity(
                                    Intent(this@ForgetActivity, VerifyotpActivity::class.java).apply {
                                        putExtra("id", id)
                                    }
                                )

                                finish()

                            } else {
                                // Optional: handle API failure message
                                Toast.makeText(this@ForgetActivity, msg, Toast.LENGTH_SHORT).show()

                                // Also clear to avoid stale data
                                forgetPassViewModel.clearForgetResponse()
                            }
                        }
                    }
                }

                // --- Collect Error Handling ---
                launch {
                    forgetPassViewModel.errorResponse.collect { error ->
                        error?.let {
                            ErrorUtil.handlerGeneralError(this@ForgetActivity, it)

                            // Clear after showing to prevent repeated errors
                            forgetPassViewModel.clearErrorResponse()
                        }
                    }
                }
            }
        }
    }

}