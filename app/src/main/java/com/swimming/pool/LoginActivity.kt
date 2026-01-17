package com.swimming.pool

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.DashboardActivity
import com.swimming.pool.databinding.ActivityLoginBinding
import com.swimming.pool.technicians.HomeActivity
import com.swimming.pool.technicians.ui.TechnicianSignUpActivity
import com.swimming.pool.utils.ErrorUtil
import com.swimming.pool.viewmodel.LoginBody
import com.swimming.pool.viewmodel.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private var userType: String = ""
    private var username: String = ""
    private var password: String = ""
    private val loginViewModel: LoginViewModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userType = SwimmingPool.encryptedPrefs.userType

        binding.etPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        binding.tvForgot.setOnClickListener {
            val intent = Intent(this, ForgetActivity::class.java)
            startActivity(intent)
        }

        binding.tvSignIn.setOnClickListener {
            if (userType == "0") {
                val intent = Intent(this@LoginActivity, SignupActivity::class.java)
                startActivity(intent)

            } else {
                val intent = Intent(this@LoginActivity, TechnicianSignUpActivity::class.java)
                startActivity(intent)
            }
        }

      binding.ivBack.setOnClickListener {
          finish()
      }

        binding.btnLogin.setOnClickListener {
            validation()
        }

        binding.ivEye.setImageResource(R.drawable.password_visible)
        binding.ivEye.setColorFilter(ContextCompat.getColor(this, R.color.black))
        binding.ivEye.setOnClickListener {
            passShowHide()
        }

        loginObserver()

    }

    private fun validation() {

        username = binding.etEmail.text.toString().trim()
        password = binding.etPassword.text.toString().trim()

        when {
            username.isEmpty() -> {
                Toast.makeText(this, "Please enter email or mobile number", Toast.LENGTH_SHORT)
                    .show()
            }

            password.isEmpty() -> {
                Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show()
            }

            else -> {
                loginApi(username, password)
            }
        }
    }

    //  Login api
    private fun loginApi(username: String, password: String) {
        val loginBody = LoginBody(password = password, username = username)
        loginViewModel.login(loginBody)
    }

    private fun loginObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                // Collect Progress Indicator in a separate coroutine
                launch {
                    loginViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    loginViewModel.loginResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success
                            val userId = response.data?.id

                            if (status == "true") {
                                SwimmingPool.encryptedPrefs.isFirstTime = false
                                SwimmingPool.encryptedPrefs.userId = userId.toString()
                                SwimmingPool.encryptedPrefs.bearerToken =
                                    "Bearer ${response.token ?: ""}"

                                Log.e("like", "userType" + userType)

                                if (userType == "0") {

                                    val intent =
                                        Intent(this@LoginActivity, DashboardActivity::class.java)
                                    startActivity(intent)
                                    finish()

                                } else if (userType == "1") {
                                    val intent =
                                        Intent(this@LoginActivity, HomeActivity::class.java)
                                    startActivity(intent)
                                    finish()
                                }

                                Toast.makeText(this@LoginActivity, msg, Toast.LENGTH_SHORT).show()

                            } else {

                                Toast.makeText(this@LoginActivity, msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                // Collect Error Handling in a separate coroutine
                launch {
                    loginViewModel.errorResponse.collect { error ->
                        if (error != null && !isFinishing && !isDestroyed) {
                            ErrorUtil.handlerGeneralError(this@LoginActivity, error)
                        }
                    }
                }
            }
        }
    }

    private fun passShowHide() {
        if (binding.etPassword.transformationMethod == HideReturnsTransformationMethod.getInstance()) {
            binding.etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
            binding.ivEye.setImageResource(R.drawable.password_visible)
        } else {
            binding.etPassword.transformationMethod = HideReturnsTransformationMethod.getInstance()
            binding.ivEye.setImageResource(R.drawable.hidden)
        }
    }

}

