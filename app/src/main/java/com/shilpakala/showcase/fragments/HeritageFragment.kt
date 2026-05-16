package com.shilpakala.showcase.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.shilpakala.showcase.adapters.HeritageAdapter
import com.shilpakala.showcase.databinding.FragmentHeritageBinding
import com.shilpakala.showcase.viewmodels.HeritageViewModel
import com.shilpakala.showcase.viewmodels.ViewModelFactory

/**
 * Heritage Story — explains carving styles like Hoysala, Chola, Pallava and
 * the living Shivarapatna tradition. Pure presentation; data is sourced from
 * SculptureRepository.heritageStyles().
 */
class HeritageFragment : Fragment() {

    private var _binding: FragmentHeritageBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HeritageViewModel by viewModels {
        ViewModelFactory(requireContext().applicationContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHeritageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = HeritageAdapter()
        binding.heritageRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.heritageRecycler.adapter = adapter

        viewModel.styles.observe(viewLifecycleOwner) { adapter.submitList(it) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
