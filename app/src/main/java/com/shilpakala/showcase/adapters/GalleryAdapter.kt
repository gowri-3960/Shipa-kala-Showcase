package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ItemSculptureCardBinding
import com.shilpakala.showcase.models.Sculpture

/**
 * Adapter for the 2-column gallery grid.
 *
 * Uses [ListAdapter] + [DiffUtil] so re-renders after refresh are cheap and
 * animated. Glide handles bitmap pooling — required to scroll smoothly through
 * 20+ high-resolution photos.
 */
class GalleryAdapter(
    private val onClick: (Sculpture) -> Unit
) : ListAdapter<Sculpture, GalleryAdapter.VH>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Sculpture>() {
            override fun areItemsTheSame(oldItem: Sculpture, newItem: Sculpture) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Sculpture, newItem: Sculpture) =
                oldItem == newItem
        }
    }

    inner class VH(val b: ItemSculptureCardBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemSculptureCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        with(holder.b) {
            titleText.text = item.title
            artistText.text = item.artist
            priceText.text = item.priceLabel()
            styleChip.text = item.style

            Glide.with(coverImage.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .centerCrop()
                .into(coverImage)

            root.setOnClickListener { onClick(item) }
        }
    }
}
