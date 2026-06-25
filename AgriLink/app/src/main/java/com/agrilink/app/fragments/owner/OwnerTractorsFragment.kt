package com.agrilink.app.fragments.owner

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.activities.AddEditTractorActivity
import com.agrilink.app.adapters.OwnerTractorAdapter
import com.agrilink.app.databinding.FragmentOwnerTractorsBinding
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.TractorViewModel

/**
 * OwnerTractorsFragment shows the owner's fleet management screen.
 * Owners can add, edit, delete tractors and toggle availability.
 */
class OwnerTractorsFragment : Fragment() {

    private var _binding: FragmentOwnerTractorsBinding? = null
    private val binding get() = _binding!!

    private val tractorViewModel: TractorViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var tractorAdapter: OwnerTractorAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOwnerTractorsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        setupRecyclerView()
        setupFab()
        observeTractors()
    }

    private fun setupRecyclerView() {
        tractorAdapter = OwnerTractorAdapter(
            onEditClick = { tractor ->
                val intent = Intent(requireContext(), AddEditTractorActivity::class.java).apply {
                    putExtra(Constants.EXTRA_TRACTOR, tractor)
                }
                startActivity(intent)
            },
            onDeleteClick = { tractor ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Tractor")
                    .setMessage("Are you sure you want to delete ${tractor.tractorName}?")
                    .setPositiveButton("Delete") { _, _ ->
                        tractorViewModel.deleteTractor(tractor.tractorId)
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            },
            onAvailabilityChange = { tractor, available ->
                tractorViewModel.setAvailability(tractor.tractorId, available)
            }
        )
        binding.rvTractors.apply {
            adapter = tractorAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupFab() {
        binding.fabAddTractor.setOnClickListener {
            startActivity(Intent(requireContext(), AddEditTractorActivity::class.java))
        }
    }

    private fun observeTractors() {
        tractorViewModel.getOwnerTractors(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val tractors = resource.data
                    if (tractors.isEmpty()) {
                        binding.tvEmpty.show()
                        binding.rvTractors.hide()
                    } else {
                        binding.tvEmpty.hide()
                        binding.rvTractors.show()
                        tractorAdapter.submitList(tractors)
                    }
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
