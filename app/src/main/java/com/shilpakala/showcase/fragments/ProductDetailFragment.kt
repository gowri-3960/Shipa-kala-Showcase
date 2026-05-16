package com.shilpakala.showcase.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.activities.FullscreenImageActivity
import com.shilpakala.showcase.adapters.GalleryThumbnailAdapter
import com.shilpakala.showcase.databinding.FragmentProductDetailBinding
import com.shilpakala.showcase.utils.WhatsAppHelper
import com.shilpakala.showcase.viewmodels.ProductDetailViewModel
import com.shilpakala.showcase.viewmodels.ViewModelFactory

class ProductDetailFragment : Fragment() {

    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!

    private val args: ProductDetailFragmentArgs by navArgs()

    private val viewModel: ProductDetailViewModel by viewModels {
        ViewModelFactory(requireContext().applicationContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.load(args.sculptureId)

        viewModel.sculpture.observe(viewLifecycleOwner) { s ->
            s ?: return@observe

            binding.titleText.text = s.title
            binding.artistText.text = getString(R.string.by_artist, s.artist, s.region)
            binding.descriptionText.text = s.description
            binding.priceText.text = s.priceLabel()
            binding.materialText.text = getString(R.string.material_value, s.material)
            binding.heightText.text = getString(R.string.height_value, s.heightCm)
            binding.styleText.text = s.style
            binding.idText.text = getString(R.string.product_id, s.id)

            // Hero image with pinch-to-zoom on tap (opens fullscreen viewer).
            Glide.with(this)
                .load(s.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .into(binding.heroImage)

            binding.heroImage.setOnClickListener { openFullscreen(s.imageUrl, s.title) }

            // Thumbnail strip — additional gallery shots if provided.
            val thumbnails = (listOf(s.imageUrl) + s.gallery).distinct()
            binding.thumbnailRecycler.layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            binding.thumbnailRecycler.adapter = GalleryThumbnailAdapter(thumbnails) { url ->
                Glide.with(this).load(url)
                    .placeholder(R.drawable.bg_image_placeholder)
                    .into(binding.heroImage)
            }

            binding.enquireButton.setOnClickListener {
                WhatsAppHelper.enquire(requireContext(), s)
            }

            binding.timelineButton.setOnClickListener {
                findNavController().navigate(
                    ProductDetailFragmentDirections.actionProductDetailToTimeline(s.id)
                )
            }

            binding.aiGenerateButton.setOnClickListener {
                viewModel.generateAiDescription()
            }
        }

        viewModel.aiLoading.observe(viewLifecycleOwner) { loading ->
            binding.aiProgress.isVisible = loading
            binding.aiGenerateButton.isEnabled = !loading
        }
        viewModel.aiDescription.observe(viewLifecycleOwner) { desc ->
            if (!desc.isNullOrBlank()) {
                binding.aiCard.isVisible = true
                binding.aiDescriptionText.text = desc
            }
        }
        viewModel.aiTitles.observe(viewLifecycleOwner) { titles ->
            if (titles.isNotEmpty()) {
                binding.aiTitlesText.isVisible = true
                binding.aiTitlesText.text = titles.joinToString(separator = "\n") { "•  $it" }
            }
        }
    }

    private fun openFullscreen(url: String, title: String) {
        val i = Intent(requireContext(), FullscreenImageActivity::class.java).apply {
            putExtra(FullscreenImageActivity.EXTRA_IMAGE_URL, url)
            putExtra(FullscreenImageActivity.EXTRA_TITLE, title)
        }
        startActivity(i)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
