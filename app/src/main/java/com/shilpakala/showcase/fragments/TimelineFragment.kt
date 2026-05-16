package com.shilpakala.showcase.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.shilpakala.showcase.adapters.TimelineAdapter
import com.shilpakala.showcase.databinding.FragmentTimelineBinding
import com.shilpakala.showcase.viewmodels.TimelineViewModel
import com.shilpakala.showcase.viewmodels.ViewModelFactory

/**
 * "Block to final statue" timeline. Vertical RecyclerView whose rows draw
 * their own connector line — see [TimelineAdapter] and item_timeline_step.xml.
 */
class TimelineFragment : Fragment() {

    private var _binding: FragmentTimelineBinding? = null
    private val binding get() = _binding!!

    private val args: TimelineFragmentArgs by navArgs()

    private val viewModel: TimelineViewModel by viewModels {
        ViewModelFactory(requireContext().applicationContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTimelineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = TimelineAdapter()
        binding.timelineRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.timelineRecycler.adapter = adapter

        viewModel.load(args.sculptureId)
        viewModel.title.observe(viewLifecycleOwner) { binding.titleText.text = it }
        viewModel.steps.observe(viewLifecycleOwner) { adapter.submitList(it) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
