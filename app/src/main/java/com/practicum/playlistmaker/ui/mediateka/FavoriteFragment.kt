package com.practicum.playlistmaker.ui.mediateka

import androidx.fragment.app.Fragment
import android.os.Bundle
import org.koin.androidx.viewmodel.ext.android.viewModel
import android.view.ViewGroup
import android.view.LayoutInflater
import android.view.View
import com.practicum.playlistmaker.databinding.FragmentFavoriteBinding
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.practicum.playlistmaker.R
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.ui.media.MediaFragment
import com.practicum.playlistmaker.ui.search.TrackAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoriteFragment: Fragment() {
    private val favoriteViewModel: FavoriteViewModel by viewModel()

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: TrackAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              avedInstanceState: Bundle?): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TrackAdapter(emptyList()) { track -> onTrackClicked(track) }

        binding.recyclerViewFavorites.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FavoriteFragment.adapter
        }

        favoriteViewModel.state.observe(viewLifecycleOwner) { state ->
            binding.favImageEmpty.isVisible = state.isEmpty
            binding.favTextEmpty.isVisible = state.isEmpty
            binding.recyclerViewFavorites.isVisible = !state.isEmpty
            adapter.submitList(state.tracks)
        }
    }

    private fun onTrackClicked(track: Track) {
        val args = bundleOf(MediaFragment.EXTRA_TRACK to track)
        findNavController().navigate(R.id.action_mediatekaFragment_to_mediaFragment, args)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}