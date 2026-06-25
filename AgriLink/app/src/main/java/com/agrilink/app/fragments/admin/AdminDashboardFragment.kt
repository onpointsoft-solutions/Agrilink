package com.agrilink.app.fragments.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.agrilink.app.databinding.FragmentAdminDashboardBinding
import com.agrilink.app.models.BookingStatus
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.formatCurrency
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.UserViewModel

/**
 * AdminDashboardFragment provides a system-wide overview for administrators.
 * Shows total users, tractors, bookings, and revenue analytics.
 */
class AdminDashboardFragment : Fragment() {

    private var _binding: FragmentAdminDashboardBinding? = null
    private val binding get() = _binding!!

    private val userViewModel: UserViewModel by viewModels()
    private val bookingViewModel: BookingViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadDashboardData()
    }

    private fun loadDashboardData() {
        // Load all users
        userViewModel.loadAllUsers()
        userViewModel.allUsers.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) {
                val users = resource.data
                binding.tvTotalUsers.text = users.size.toString()
                binding.tvTotalFarmers.text = users.count { it.role == "farmer" }.toString()
                binding.tvTotalOwners.text = users.count { it.role == "owner" }.toString()
                binding.tvSuspended.text = users.count { it.isSuspended }.toString()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
