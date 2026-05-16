package com.shilpakala.showcase.fragments

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.FragmentAddSculptureBinding
import com.shilpakala.showcase.viewmodels.AddSculptureViewModel
import com.shilpakala.showcase.viewmodels.ViewModelFactory

/**
 * Form for an artist to upload their own piece: photo, title, description,
 * material, dimensions and price.
 */
class AddSculptureFragment : Fragment() {

    private var _binding: FragmentAddSculptureBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AddSculptureViewModel by viewModels {
        ViewModelFactory(requireContext().applicationContext)
    }

    /** Modern photo picker — no runtime permission required on Android 13+. */
    private val pickPhoto = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        viewModel.onImagePicked(uri)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddSculptureBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.pickImageButton.setOnClickListener { launchPicker() }
        binding.imagePreview.setOnClickListener { launchPicker() }

        binding.saveButton.setOnClickListener {
            viewModel.save(
                title = binding.titleInput.text?.toString().orEmpty(),
                description = binding.descriptionInput.text?.toString().orEmpty(),
                artist = binding.artistInput.text?.toString().orEmpty(),
                region = binding.regionInput.text?.toString().orEmpty(),
                material = binding.materialInput.text?.toString().orEmpty(),
                style = binding.styleInput.text?.toString().orEmpty(),
                heightCm = binding.heightInput.text?.toString().orEmpty(),
                price = binding.priceInput.text?.toString().orEmpty(),
                currency = "INR"
            )
        }

        binding.cancelButton.setOnClickListener { findNavController().popBackStack() }

        viewModel.imageUri.observe(viewLifecycleOwner) { uri ->
            if (uri != null) {
                binding.imagePreview.isVisible = true
                binding.pickImageHint.isVisible = false
                Glide.with(this)
                    .load(uri)
                    .placeholder(R.drawable.bg_image_placeholder)
                    .centerCrop()
                    .into(binding.imagePreview)
                binding.pickImageButton.text = getString(R.string.change_photo)
            } else {
                binding.imagePreview.isVisible = false
                binding.pickImageHint.isVisible = true
                binding.pickImageButton.text = getString(R.string.choose_photo)
            }
        }

        viewModel.saving.observe(viewLifecycleOwner) { saving ->
            binding.savingProgress.isVisible = saving
            binding.saveButton.isEnabled = !saving
            binding.cancelButton.isEnabled = !saving
        }

        viewModel.error.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrBlank()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()
                viewModel.consumeError()
            }
        }

        viewModel.saved.observe(viewLifecycleOwner) { id ->
            if (!id.isNullOrBlank()) {
                viewModel.consumeSavedEvent()
                Toast.makeText(
                    requireContext(),
                    getString(R.string.artwork_saved),
                    Toast.LENGTH_SHORT
                ).show()
                findNavController().popBackStack()
            }
        }
    }

    private fun launchPicker() {
        pickPhoto.launch(
            PickVisualMediaRequest(
                ActivityResultContracts.PickVisualMedia.ImageOnly
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
