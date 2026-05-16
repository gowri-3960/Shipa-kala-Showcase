package com.shilpakala.showcase.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.shilpakala.showcase.adapters.GalleryAdapter
import com.shilpakala.showcase.databinding.FragmentGalleryBinding
import com.shilpakala.showcase.viewmodels.GalleryViewModel
import com.shilpakala.showcase.viewmodels.ViewModelFactory

/**
 * Two-column grid of sculptures (the gallery home).
 *
 * Tapping a card navigates into the product detail screen via the Navigation
 * Component, passing the sculpture id as a SafeArg.
 */
class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GalleryViewModel by viewModels {
        ViewModelFactory(requireContext().applicationContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = GalleryAdapter { sculpture ->
            findNavController().navigate(
                GalleryFragmentDirections.actionGalleryToProductDetail(sculpture.id)
            )
        }
        binding.gridRecycler.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.gridRecycler.adapter = adapter
        binding.gridRecycler.setHasFixedSize(true)

        binding.swipeRefresh.setOnRefreshListener { viewModel.load() }

        viewModel.items.observe(viewLifecycleOwner) { adapter.submitList(it) }
        viewModel.loading.observe(viewLifecycleOwner) { binding.swipeRefresh.isRefreshing = it }
        viewModel.error.observe(viewLifecycleOwner) { msg ->
            binding.errorText.visibility = if (msg.isNullOrBlank()) View.GONE else View.VISIBLE
            binding.errorText.text = msg
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
