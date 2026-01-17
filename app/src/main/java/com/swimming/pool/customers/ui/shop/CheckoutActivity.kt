package com.swimming.pool.customers.ui.shop

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.AddressAdapter
import com.swimming.pool.customers.ui.adapters.CartAdapter
import com.swimming.pool.data.Address
import com.swimming.pool.databinding.ActivityCheckoutBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class CheckoutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCheckoutBinding
    private lateinit var ivBack: ImageView
    private lateinit var tvAddress: TextView
    private lateinit var tvChangeAddress: TextView
    private lateinit var btnConfirmPay: Button

    private val addressList = mutableListOf(
        Address("Mahesh", "B-36", "SBI Bank", "Noida", "Uttar Pradesh", "201301", "8449046398", "Office"),
        Address("Ramesh", "C-12", "Near Metro", "Delhi", "Delhi", "110092", "9876543210", "Home")
    )

    lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

         binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvAddress = findViewById(R.id.tvAddress)
        ivBack = findViewById(R.id.ivBack)
        tvChangeAddress = findViewById(R.id.tvChangeAddress)
        btnConfirmPay = findViewById(R.id.btnConfirmPay)

        ivBack.setOnClickListener {
            finish()
        }

        val text =
            "By placing the order, you agree to Pool Business Terms of Use and Privacy Policy"

        val spannable = SpannableString(text)

        // Terms of Use
        val termsStart = text.indexOf("Terms of Use")
        val termsEnd = termsStart + "Terms of Use".length

        spannable.setSpan(
            ForegroundColorSpan(Color.BLUE),
            termsStart,
            termsEnd,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                // TODO: Open Terms of Use screen or WebView
            }

        }, termsStart, termsEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        // Privacy Policy
        val privacyStart = text.indexOf("Privacy Policy")
        val privacyEnd = privacyStart + "Privacy Policy".length

        spannable.setSpan(
            ForegroundColorSpan(Color.BLUE),
            privacyStart,
            privacyEnd,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                // TODO: Open Privacy Policy screen or WebView
            }

        }, privacyStart, privacyEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        binding.termsTv.text = spannable
        binding.termsTv.movementMethod = LinkMovementMethod.getInstance()
        binding.termsTv.highlightColor = Color.TRANSPARENT

        binding.btnConfirmPay.setOnClickListener {
            val intent = Intent(this@CheckoutActivity, PaymentSuccessActivity::class.java)
            startActivity(intent)
        }

        binding.tvCoupons.setOnClickListener {
          val intent = Intent(this@CheckoutActivity, ApplyCouponActivity::class.java)
            startActivity(intent)
        }


        tvChangeAddress.setOnClickListener {
            openAddressPopup()
            //Toast.makeText(this, "Change address clicked", Toast.LENGTH_SHORT).show()
        }
    }

    // address popup dialog
    private fun openAddressPopup() {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottomsheet_address_list, null)
        bottomSheetDialog.setContentView(view)

        val rvAddress = view.findViewById<RecyclerView>(R.id.rvAddressList)
        val btnClose = view.findViewById<Button>(R.id.btnClose)
        val tvAddNew = view.findViewById<TextView>(R.id.tvAddNew)

        rvAddress.layoutManager = LinearLayoutManager(this)

        // Adapter with Edit & Delete callbacks
        val adapter = AddressAdapter(
            addressList,
            onEditClick = { address, position ->
                Toast.makeText(this, "Edit ${address.userName}", Toast.LENGTH_SHORT).show()
                // Optional: Open edit dialog here
            },
            onDeleteClick = { address, position ->
                addressList.removeAt(position)      // remove from list
                rvAddress.adapter?.notifyItemRemoved(position)
                Toast.makeText(this, "Deleted ${address.userName}", Toast.LENGTH_SHORT).show()
            }
        )

        tvAddNew.setOnClickListener {
            val intent = Intent(this, AddressActivity::class.java)
            startActivity(intent)
        }

        rvAddress.adapter = adapter

        btnClose.setOnClickListener { bottomSheetDialog.dismiss() }

        bottomSheetDialog.show()
    }

}