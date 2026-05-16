package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ItemGalleryThumbnailBinding

/**
 * Horizontal thumbnail strip used on the Product Detail screen.
 * Tapping a thumbnail asks the host fragment to swap the hero image
 * (and optionally open it in fullscreen via the click callback).
 */
class GalleryThumbnailAdapter(
    private val urls: List<String>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<GalleryThumbnailAdapter.VH>() {

    inner class VH(val b: ItemGalleryThumbnailBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemGalleryThumbnailBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(b)
    }

    override fun getItemCount(): Int = urls.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val url = urls[position]
        Glide.with(holder.b.thumbImage.context)
            .load(url)
            .placeholder(R.drawable.bg_image_placeholder)
            .centerCrop()
            .into(holder.b.thumbImage)
        holder.b.root.setOnClickListener { onClick(url) }
    }
}
