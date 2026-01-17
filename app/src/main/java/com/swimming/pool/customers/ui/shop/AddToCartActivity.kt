package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.swimming.pool.R
import com.swimming.pool.databinding.ActivityAddToCartBinding
import dagger.hilt.android.AndroidEntryPoint

enum class CheckoutStep {
    SHOPPING, ADDRESS, PAYMENT
}

@AndroidEntryPoint
class AddToCartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddToCartBinding
    private var currentStep = CheckoutStep.SHOPPING

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddToCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadFragment(ShoppingFragment(), false)
        updateStepper()

        setupClicks()
    }

    // Fragment Loader
    private fun loadFragment(fragment: Fragment, addToBackStack: Boolean = true) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.checkoutFragmentContainer, fragment)

        if (addToBackStack) transaction.addToBackStack(null)

        transaction.commit()
    }

    // Click Listeners
    private fun setupClicks() {

        binding.btnCheckout.setOnClickListener {
            when (currentStep) {

                CheckoutStep.SHOPPING -> {
                    currentStep = CheckoutStep.ADDRESS
                    loadFragment(AddressFragment())
                    binding.tvBag.text = "ADDRESS"
                    updateStepper()

                }

                CheckoutStep.ADDRESS -> {
                    currentStep = CheckoutStep.PAYMENT
                    loadFragment(PaymentFragment())
                    binding.tvBag.text = "PAYMENT"
                    binding.btnCheckout.text = "Pay Now"
                    updateStepper()
                }

                CheckoutStep.PAYMENT -> {
                  val intent = Intent(this@AddToCartActivity, PaymentSuccessActivity::class.java)
                    startActivity(intent)
                }
            }
        }

        binding.ivBack.setOnClickListener {
            handleBack()
        }
    }

    // Back Handling
    private fun handleBack() {
        when (currentStep) {

            CheckoutStep.SHOPPING -> {
                finish()
            }

            CheckoutStep.ADDRESS -> {
                currentStep = CheckoutStep.SHOPPING
                supportFragmentManager.popBackStack()
                binding.tvBag.text = "SHOPPING BAG"
                updateStepper()
            }

            CheckoutStep.PAYMENT -> {
                currentStep = CheckoutStep.ADDRESS
                supportFragmentManager.popBackStack()
                binding.btnCheckout.text = "Continue"
                binding.tvBag.text = "ADDRESS"
                updateStepper()
            }
        }
    }

    // Stepper UI
    private fun updateStepper() {
        when (currentStep) {

            CheckoutStep.SHOPPING -> {

                binding.begViewLine.setBackgroundColor(getColor(R.color.white))
                binding.addressViewLine.setBackgroundColor(getColor(R.color.gray))
                binding.paymentViewLine.setBackgroundColor(getColor(R.color.gray))

            }

            CheckoutStep.ADDRESS -> {

                binding.begViewLine.setBackgroundColor(getColor(R.color.white))
                binding.addressViewLine.setBackgroundColor(getColor(R.color.white))
                binding.paymentViewLine.setBackgroundColor(getColor(R.color.gray))

            }

            CheckoutStep.PAYMENT -> {

                binding.begViewLine.setBackgroundColor(getColor(R.color.white))
                binding.addressViewLine.setBackgroundColor(getColor(R.color.white))
                binding.paymentViewLine.setBackgroundColor(getColor(R.color.white))
            }
        }
    }
}






