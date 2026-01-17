package com.swimming.pool

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.databinding.ActivitySignupBinding
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.SignupBody
import com.swimming.pool.viewmodel.SignupViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class SignupActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignupBinding
    private var name: String = ""
    private var email: String = ""
    private var mobileNo: String = ""
    private var password: String = ""
    private val signupViewModel: SignupViewModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvSignIn.setOnClickListener {
            finish()
        }

        binding.loginText.setOnClickListener {
            validation()
        }

        signupObserver()
    }

    private fun validation() {
        name = binding.nameEditText.text.toString().trim()
        email = binding.emailEditText.text.toString().trim()
        mobileNo = binding.mobileNoEditText.text.toString().trim()
        password = binding.passwordEditText.text.toString().trim()

        when {
            name.isEmpty() -> {
                Toast.makeText(this, "Please enter Username", Toast.LENGTH_SHORT).show()
            }
            email.isEmpty() -> {
                Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT)
                    .show()
            }
            mobileNo.isEmpty() -> {
                Toast.makeText(this, "Please enter mobile Number", Toast.LENGTH_SHORT)
                    .show()
            }
            password.isEmpty() -> {
                Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT)
                    .show()
            }
            else -> {
                signupApi(name,email,mobileNo,password)
            }
        }
    }

    private fun signupApi(name: String, email: String, mobileNo: String, password: String) {
        val body = SignupBody(username = name, password = password, email = email, phoneNumber = mobileNo)
        signupViewModel.signUp(body)
    }

    private fun signupObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Collect Progress Indicator in a separate coroutine
                launch {
                    signupViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    signupViewModel.signupResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            //val status = response.success

                            Toast.makeText(this@SignupActivity, msg, Toast.LENGTH_SHORT).show()
                                // startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                                // nextActivity(showLogo)
                            finish()

                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    signupViewModel.errorResponse.collect { error ->
                        if (error != null) {
                            ErrorUtil.handlerGeneralError(this@SignupActivity, error)
                        }
                    }
                }
            }
        }
    }
}