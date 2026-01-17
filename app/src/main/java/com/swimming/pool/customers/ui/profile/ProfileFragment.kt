package com.swimming.pool.customers.ui.profile

import android.app.Dialog
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.Toast
import android.graphics.Color
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.swimming.pool.BuildConfig
import com.swimming.pool.MainActivity
import com.swimming.pool.R
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.customers.ui.equipment.EquipmentActivity
import com.swimming.pool.customers.ui.myorders.MyOrdersActivity
import com.swimming.pool.customers.ui.setting.SettingActivity
import com.swimming.pool.customers.ui.shop.AddressActivity
import com.swimming.pool.customers.ui.wishlist.WishlistActivity
import com.swimming.pool.databinding.FragmentProfileBinding
import com.swimming.pool.utils.ErrorUtil
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private val profileViewModel: ProfileViewModel by viewModels()
    private var userId = ""
    private val progressDialog by lazy { CustomProgressDialog(requireActivity()) }
    companion object {
        fun newInstance() = ProfileFragment()
    }

    //private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        userId = SwimmingPool.encryptedPrefs.userId

        getProfileApi()
        profileObserver()


        binding.imgProfile.setOnClickListener {
            val intent = Intent(requireContext(), ProfileActivity::class.java)
            startActivity(intent)
        }

        binding.cardSettings.setOnClickListener {
            val intent = Intent(requireContext(), SettingActivity::class.java)
            startActivity(intent)
        }

        binding.cardSettings.setOnClickListener {
            val intent = Intent(requireContext(), SettingActivity::class.java)
            startActivity(intent)
        }

        binding.cardMyAddress.setOnClickListener {
            val intent = Intent(requireContext(), AddressActivity::class.java)
            startActivity(intent)
        }

        binding.cardEquipment.setOnClickListener {
            val intent = Intent(requireContext(), EquipmentActivity::class.java)
            startActivity(intent)
        }

        binding.cardMyOrders.setOnClickListener {
            val intent = Intent(requireContext(), MyOrdersActivity::class.java)
            startActivity(intent)
        }

        binding.cardWishlist.setOnClickListener {
            val intent = Intent(requireContext(), WishlistActivity::class.java)
            startActivity(intent)
        }

        binding.cardPoolIssue.setOnClickListener {
            val intent = Intent(requireContext(), CustomerServiceActivity::class.java)
            startActivity(intent)
        }

        binding.btnEditProfile.setOnClickListener {
            val intent = Intent(requireContext(), ProfileActivity::class.java)
            startActivity(intent)
        }

       binding.cardLogout.setOnClickListener {
           logoutDialog()
       }

    }

    // get profile api
    private fun getProfileApi() {
        val profileBody = ProfileBody( userId = userId)
        profileViewModel.profile(profileBody)
    }

    private fun profileObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Collect Progress Indicator in a separate coroutine
                launch {
                    profileViewModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    profileViewModel.profileResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success

                            if (response.success == "true") {
                                val data = response.data
                                val users = response.data?.image
                                // Load Profile Image
                                // Glide.with(this).load(users.image).placeholder(R.drawable.profile).into(binding.profileImg)

                                binding.tvUserName.setText(data?.name ?: "")
                                binding.tvEmail.setText(data?.email ?: "")

                                if (users != null){
                                    Glide.with(requireContext()).load("${BuildConfig.IMAGE_KEY}$users").into(binding.imgProfile)
                                }

                            } else {
                                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                            }
                            //Toast.makeText(this@ProfileActivity, msg, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }

            // Collect Error Handling in a separate coroutine
            launch {
                profileViewModel.errorResponse.collect { error ->
                    if (error != null) {
                        ErrorUtil.handlerGeneralError(requireContext(), error)
                    }
                }
            }
        }
    }

    // logout dialog
    private fun logoutDialog(){
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.logout_dialog)
        dialog.setCancelable(true)

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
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

