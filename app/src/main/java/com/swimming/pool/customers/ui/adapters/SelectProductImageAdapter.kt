package com.swimming.pool.customers.ui.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R

class SelectProductImageAdapter (
    private val mediaList: MutableList<Uri>,
    private val onRemove: (Int) -> Unit
) : RecyclerView.Adapter<SelectProductImageAdapter.MediaViewHolder>() {

    inner class MediaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgMedia: ImageView = view.findViewById(R.id.imgMedia)
        val imgRemove: ImageView = view.findViewById(R.id.imgRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MediaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_img, parent, false)
        return MediaViewHolder(view)
    }

    override fun getItemCount() = mediaList.size

    override fun onBindViewHolder(holder: MediaViewHolder, position: Int) {
        holder.imgMedia.setImageURI(mediaList[position])
        Glide.with(holder.imgMedia.context)
            .load(mediaList[position])
            .into(holder.imgMedia)



        holder.imgRemove.setOnClickListener {
            onRemove(position)
        }
    }
}