package com.swimming.pool.technicians.ui.setting

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import androidx.lifecycle.ViewModelProvider
import com.swimming.pool.MainActivity
import com.swimming.pool.R
import com.swimming.pool.databinding.FragmentSettingBinding

class SettingFragment : Fragment() {

    private var _binding: FragmentSettingBinding? = null
    private val binding get() = _binding!!

    companion object {
        fun newInstance() = SettingFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {

        val recordViewModel = ViewModelProvider(this).get(SettingViewModel::class.java)

        _binding = FragmentSettingBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.layoutPersonalInfo.setOnClickListener {
            val intent = Intent(requireContext(), TechnicianProfileActivity::class.java)
            startActivity(intent)
        }

        binding.layoutChangePass.setOnClickListener {
            val intent = Intent(requireContext(), TechChangePassActivity::class.java)
            startActivity(intent)
        }

        binding.layoutNotification.setOnClickListener {
            val intent = Intent(requireContext(), TechNotificationActivity::class.java)
            startActivity(intent)
        }

        binding.profileCard.setOnClickListener {
            val intent = Intent(requireContext(), UpdateTechnicianProfileActivity::class.java)
            startActivity(intent)
        }

        binding.layoutAlertNotification.setOnClickListener {
            val intent = Intent(requireContext(), AlertNotificationSettingsActivity::class.java)
            startActivity(intent)
        }

        binding.layoutCardLogout.setOnClickListener {
            logoutDialog()
        }

        return root
    }

    // logout dialog
    private fun logoutDialog() {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.logout_dialog)
        dialog.setCancelable(true)

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val btnCancel = dialog?.findViewById<Button>(R.id.btnCancel)
        val btnLogout = dialog?.findViewById<Button>(R.id.btnLogout)

        btnCancel?.setOnClickListener {
            dialog?.dismiss()
        }

        btnLogout?.setOnClickListener {
            val intent = Intent(requireContext(), MainActivity::class.java)
            startActivity(intent)
        }

        dialog.show()
    }

}