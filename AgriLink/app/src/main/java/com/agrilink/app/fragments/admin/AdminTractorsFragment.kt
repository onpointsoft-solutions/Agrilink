package com.agrilink.app.fragments.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.TractorAdapter
import com.agrilink.app.databinding.FragmentAdminTractorsBinding
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.TractorViewModel

/**
 * AdminTractorsFragment allows admins to view all tractors in the system.
 */
class AdminTractorsFragment : Fragment() {

    private var _binding: FragmentAdminTractorsBinding? = null
    private val binding get() = _binding!!
    private val tractorViewModel: TractorViewModel by viewModels()
    private lateinit var tractorAdapter: TractorAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminTractorsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tractorAdapter = TractorAdapter { }
        binding.rvTractors.apply {
            adapter = tractorAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
        tractorViewModel.getAllAvailableTractors().observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    tractorAdapter.submitList(resource.data)
                }
                is Resource.Error -> binding.progressBar.hide()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
