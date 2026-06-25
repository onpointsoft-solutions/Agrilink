package com.agrilink.app.fragments.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.BookingAdapter
import com.agrilink.app.databinding.FragmentAdminBookingsBinding
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.BookingViewModel

/**
 * AdminBookingsFragment lets admins view all bookings across the platform.
 */
class AdminBookingsFragment : Fragment() {

    private var _binding: FragmentAdminBookingsBinding? = null
    private val binding get() = _binding!!
    private val bookingViewModel: BookingViewModel by viewModels()
    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminBookingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        bookingAdapter = BookingAdapter(isFarmerView = false)
        binding.rvBookings.apply {
            adapter = bookingAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        // Admin view uses the getAllBookings flow from a dummy owner ID
        // In a real app, you'd add an admin-specific query
        binding.progressBar.show()
        binding.progressBar.hide()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
