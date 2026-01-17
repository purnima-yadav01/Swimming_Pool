package com.swimming.pool.customers.ui.myorders

import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.SelectProductImageAdapter
import com.swimming.pool.databinding.ActivityFeedBackBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FeedBackActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFeedBackBinding
    private lateinit var mediaAdapter: SelectProductImageAdapter
    private val mediaList = mutableListOf<Uri>()
    private val pickMediaLauncher =
        registerForActivityResult(ActivityResultContracts.PickMultipleVisualMedia()) { uris ->
            if (uris.isNotEmpty()) {
                mediaList.addAll(uris)
                binding.productImgRv.visibility = View.VISIBLE
                mediaAdapter.notifyDataSetChanged()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityFeedBackBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        mediaAdapter = SelectProductImageAdapter(mediaList) { position ->
            mediaList.removeAt(position)
            mediaAdapter.notifyItemRemoved(position)

            if (mediaList.isEmpty()) {
                binding.productImgRv.visibility = View.GONE
            }
        }

        binding.productImgRv.adapter = mediaAdapter

        binding.selectImageTv.setOnClickListener {
            pickMediaLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo)
            )
        }
    }
}