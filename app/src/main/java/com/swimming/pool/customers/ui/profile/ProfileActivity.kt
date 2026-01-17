package com.swimming.pool.customers.ui.profile

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.ContentResolver
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.google.android.material.card.MaterialCardView
import com.swimming.pool.BuildConfig
import com.swimming.pool.R
import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.classes.CustomProgressDialog
import com.swimming.pool.databinding.ActivityProfileBinding
import com.swimming.pool.utils.ErrorUtil
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import kotlin.getValue
import kotlin.io.copyTo

@AndroidEntryPoint
class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private var selectedImageFile: File? = null
    private val CAMERA_PERMISSION_CODE = 101
    private var userId = ""
    private var emailId = ""
    private var UserName = ""
    private var address = ""
    private var mobileNumber = ""
    private val profileViewModel: ProfileViewModel by viewModels()
    private val profileUpdateModel: ProfileUpdateModel by viewModels()
    private val progressDialog by lazy { CustomProgressDialog(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //setContentView(R.layout.activity_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userId = SwimmingPool.encryptedPrefs.userId

        getProfileApi()
        profileObserver()

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.tvChangePhoto.setOnClickListener {
            requestCameraPermission()
        }

        binding.btnUpdate.setOnClickListener {
            if (validation()) {
                getUpdateProfile()
                Log.e("success", "Userid  $userId")
            }
        }

        updateProfileObserver()
    }

    private fun requestCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), CAMERA_PERMISSION_CODE)
        } else {
            selectImage()
        }
    }

    private fun selectImage() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_select_image, null)
        val dialog = android.app.AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val cameraLayout = dialogView.findViewById<MaterialCardView>(R.id.cameraLayout)
        val galleryLayout = dialogView.findViewById<MaterialCardView>(R.id.galleryLayout)
        val btnCancel = dialogView.findViewById<ImageView>(R.id.btnCancel)

        cameraLayout.setOnClickListener {
            openCamera()
            dialog.dismiss()
        }

        galleryLayout.setOnClickListener {
            openGallery()
            dialog.dismiss()
        }

        btnCancel.setOnClickListener { dialog.dismiss() }

        dialog.show()
    }

    private fun openCamera() {
        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (cameraIntent.resolveActivity(packageManager) != null) {
            takePictureLauncher.launch(cameraIntent)
        }
    }

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val imageBitmap = result.data?.extras?.get("data") as? Bitmap

            if (imageBitmap != null) {
                selectedImageFile = bitmapToFile(imageBitmap)
                Log.e("imageType", "image type1       $selectedImageFile")
                setImageOnImageView(selectedImageFile)
                binding.imgProfile.setImageBitmap(imageBitmap)
            } else {
                Toast.makeText(this, "Failed to capture image", Toast.LENGTH_SHORT).show()
            }
        } else {

        }
    }

    private fun setImageOnImageView(imageFile: File?) {
        if (imageFile != null) {
            val bitmap = MediaStore.Images.Media.getBitmap(
                contentResolver, Uri.fromFile(imageFile)
            )
            binding.imgProfile.setImageBitmap(bitmap)
        }
    }

    private fun bitmapToFile(bitmap: Bitmap): File {
        // Create a file in the cache directory
        val file = File(cacheDir, "image.jpg")

        // Convert the bitmap to a byte array
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)
        val bitmapData = byteArrayOutputStream.toByteArray()

        // Write the bytes into the file
        FileOutputStream(file).use { fileOutputStream ->
            fileOutputStream.write(bitmapData)
            fileOutputStream.flush()
        }
        return file
    }

    @SuppressLint("IntentReset")
    private fun openGallery() {
        val galleryIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        galleryIntent.type = "image/*" // Allow all image types
        selectImageLauncher.launch(galleryIntent)
    }

    private val selectImageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val selectedImageUri = data.data
                    if (selectedImageUri != null) {
                        selectedImageFile = convertUriToFile(selectedImageUri)
                        if (selectedImageFile != null) {
                            // Now you have the image file in File format, you can use it as needed.
                            Log.e("imagetype", "imagetype2       $selectedImageFile")
                            setImageOnImageView(selectedImageFile)
                        } else {
                            // Handle the case where conversion to File failed
                            // showToast("Error converting URI to File")
                        }
                    }
                }
            }
        }

    private fun convertUriToFile(uri: Uri): File? {
        try {
            val inputStream: InputStream? = contentResolver.openInputStream(uri)
            if (inputStream != null) {
                val fileName = getFileNameFromUri(uri)
                val outputFile = File(cacheDir, fileName)
                val outputStream = FileOutputStream(outputFile)
                inputStream.use { input ->
                    outputStream.use { output ->
                        input.copyTo(output)
                    }
                }

                return outputFile
            }

        } catch (e: Exception) {
            // Log the exception for debugging purposes

        }

        return null
    }

    private fun getFileNameFromUri(uri: Uri): String {
        var result: String? = null
        val contentResolver: ContentResolver = contentResolver
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val displayNameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (displayNameIndex != -1) {
                    result = it.getString(displayNameIndex)
                }
            }
        }
        return result ?: "file"
    }


    // get profile Api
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

                                binding.etName.setText(data?.name ?: "")
                                binding.etEmail.setText(data?.email ?: "")
                                binding.etMobile.setText(data?.phoneNumber ?: "")
                                binding.etAddress.setText(data?.address ?: "")
                                //binding.etPassword.setText(data?.password ?: "")

                                if (users != null){
                                    Glide.with(this@ProfileActivity).load("${BuildConfig.IMAGE_KEY}$users").into(binding.imgProfile)
                                }

                            } else {
                                Toast.makeText(this@ProfileActivity, msg, Toast.LENGTH_SHORT).show()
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
                        ErrorUtil.handlerGeneralError(this@ProfileActivity, error)
                    }
                }
            }
        }
    }

    private fun getUpdateProfile() {
        UserName = binding.etName.text.toString()
        emailId = binding.etEmail.text.toString()
        mobileNumber = binding.etMobile.text.toString()
        address = binding.etAddress.text.toString()

        Log.e("success", "    UserId    $userId")
        updateApi(emailId,mobileNumber,UserName,address)
    }

    // update profile api
    private fun updateApi(emailId: String, mobileNumber: String, userName: String, address: String) {
        val userIds = userId.toRequestBody(MultipartBody.FORM)
        val userNames = userName.toRequestBody(MultipartBody.FORM)
        val emailIds = emailId.toRequestBody(MultipartBody.FORM)
        val mobileNumbers = mobileNumber.toRequestBody(MultipartBody.FORM)
        val addresss = address.toRequestBody(MultipartBody.FORM)

        val uploadedPIFile =
            selectedImageFile?.let { RequestBody.create("*image/*".toMediaTypeOrNull(), it) }?.let {
                MultipartBody.Part.createFormData("image", selectedImageFile?.name, it)
            }

        Log.e("AllData", "  Data  $emailIds $mobileNumbers $userNames $addresss $userIds $ $uploadedPIFile")

        profileUpdateModel.profileUpdate(userIds,userNames,emailIds,mobileNumbers,addresss,uploadedPIFile)
    }

    private fun updateProfileObserver() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Collect Progress Indicator in a separate coroutine
                launch {
                    profileUpdateModel.progressIndicator.collect { isLoading ->
                        if (isLoading) {
                            progressDialog.start(getString(R.string.please_wait))
                        } else {
                            progressDialog.stop()
                        }
                    }
                }

                // Collect API Response in a separate coroutine
                launch {
                    profileUpdateModel.profileUpdateResponse.collect { response ->
                        if (response != null) {
                            val msg = response.message
                            val status = response.success

                            getProfileApi()

                            if (status == "true") {
                                Toast.makeText(this@ProfileActivity, msg, Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(this@ProfileActivity, msg, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }

            // Collect Error Handling in a separate coroutine
            launch {
                profileUpdateModel.errorResponse.collect { error ->
                    if (error != null) {
                        ErrorUtil.handlerGeneralError(this@ProfileActivity, error)
                    }
                }
            }
        }
    }

    private fun validation(): Boolean {
        return when {
            binding.etName.text.toString().trim().isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_user_name), Toast.LENGTH_SHORT).show()
                false
            }
            binding.etEmail.text.toString().trim().isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_email_id), Toast.LENGTH_SHORT).show()
                false
            }
            binding.etMobile.text.toString().trim().isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_mobile_number), Toast.LENGTH_SHORT).show()
                false
            }
            binding.etAddress.text.toString().trim().isEmpty() -> {
                Toast.makeText(this, getString(R.string.please_enter_your_dob), Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }
}