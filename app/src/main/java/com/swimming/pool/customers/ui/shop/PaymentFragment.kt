package com.swimming.pool.customers.ui.shop

import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.graphics.Color
import android.view.ViewGroup
import com.swimming.pool.databinding.FragmentPaymentBinding


class PaymentFragment : Fragment() {
    private lateinit var binding: FragmentPaymentBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentPaymentBinding.inflate(inflater, container, false)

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

        return binding.root
    }
}
