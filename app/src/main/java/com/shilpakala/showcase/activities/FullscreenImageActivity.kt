package com.shilpakala.showcase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ActivityFullscreenImageBinding

/**
 * Edge-to-edge image viewer with PhotoView's pinch-to-zoom.
 * Intent extras:
 *  - [EXTRA_IMAGE_URL] the URL to display
 *  - [EXTRA_TITLE]     optional caption shown over the close button
 */
class FullscreenImageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFullscreenImageBinding

    companion object {
        const val EXTRA_IMAGE_URL = "extra_image_url"
        const val EXTRA_TITLE = "extra_title"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFullscreenImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url = intent.getStringExtra(EXTRA_IMAGE_URL).orEmpty()
        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        binding.titleText.text = title

        Glide.with(this)
            .load(url)
            .placeholder(R.drawable.bg_image_placeholder)
            .into(binding.photoView)

        binding.closeButton.setOnClickListener { finish() }
    }
}
