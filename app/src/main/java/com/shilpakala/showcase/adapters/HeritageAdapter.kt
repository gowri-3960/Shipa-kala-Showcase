package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ItemHeritageStyleBinding
import com.shilpakala.showcase.models.HeritageStyle

class HeritageAdapter :
    ListAdapter<HeritageStyle, HeritageAdapter.VH>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<HeritageStyle>() {
            override fun areItemsTheSame(oldItem: HeritageStyle, newItem: HeritageStyle) =
                oldItem.name == newItem.name
            override fun areContentsTheSame(oldItem: HeritageStyle, newItem: HeritageStyle) =
                oldItem == newItem
        }
    }

    inner class VH(val b: ItemHeritageStyleBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemHeritageStyleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val style = getItem(position)
        with(holder.b) {
            nameText.text = style.name
            eraText.text = style.era
            originText.text = style.origin
            descriptionText.text = style.description
            Glide.with(coverImage.context)
                .load(style.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .centerCrop()
                .into(coverImage)
        }
    }
}
