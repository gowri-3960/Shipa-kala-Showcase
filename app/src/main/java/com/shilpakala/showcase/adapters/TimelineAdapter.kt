package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ItemTimelineStepBinding
import com.shilpakala.showcase.models.TimelineStep

/**
 * Vertical "block to final statue" stepper.
 *
 * Each row paints the connector dot and a thin gold line. The first row hides
 * the line above and the last row hides the line below — that way the timeline
 * starts and ends cleanly without extra layout files.
 */
class TimelineAdapter :
    ListAdapter<TimelineStep, TimelineAdapter.VH>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<TimelineStep>() {
            override fun areItemsTheSame(oldItem: TimelineStep, newItem: TimelineStep) =
                oldItem.stage == newItem.stage && oldItem.dayLabel == newItem.dayLabel

            override fun areContentsTheSame(oldItem: TimelineStep, newItem: TimelineStep) =
                oldItem == newItem
        }
    }

    inner class VH(val b: ItemTimelineStepBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemTimelineStepBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val step = getItem(position)
        with(holder.b) {
            stageText.text = step.stage
            dayText.text = step.dayLabel
            descriptionText.text = step.description

            Glide.with(stepImage.context)
                .load(step.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .centerCrop()
                .into(stepImage)

            connectorTop.visibility = if (position == 0) View.INVISIBLE else View.VISIBLE
            connectorBottom.visibility = if (position == itemCount - 1) View.INVISIBLE else View.VISIBLE
        }
    }
}
