package com.agrilink.app.fragments.shared

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.NotificationAdapter
import com.agrilink.app.databinding.FragmentNotificationsBinding
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.NotificationViewModel

/**
 * NotificationsFragment shows all in-app notifications for the current user.
 * Works for both farmers and owners — shared fragment.
 */
class NotificationsFragment : Fragment() {

    private var _binding: FragmentNotificationsBinding? = null
    private val binding get() = _binding!!

    private val notificationViewModel: NotificationViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var notificationAdapter: NotificationAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        setupRecyclerView()
        setupMarkAllRead()
        observeNotifications()
    }

    private fun setupRecyclerView() {
        notificationAdapter = NotificationAdapter { notification ->
            // Mark notification as read when tapped
            notificationViewModel.markAsRead(prefManager.userId, notification.notificationId)
        }
        binding.rvNotifications.apply {
            adapter = notificationAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupMarkAllRead() {
        binding.btnMarkAllRead.setOnClickListener {
            notificationViewModel.markAllAsRead(prefManager.userId)
        }
    }

    private fun observeNotifications() {
        notificationViewModel.getUserNotifications(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val notifications = resource.data
                    if (notifications.isEmpty()) {
                        binding.tvEmpty.show()
                        binding.rvNotifications.hide()
                        binding.btnMarkAllRead.hide()
                    } else {
                        binding.tvEmpty.hide()
                        binding.rvNotifications.show()
                        binding.btnMarkAllRead.show()
                        notificationAdapter.submitList(notifications)
                        // Show unread count in toolbar
                        val unread = notifications.count { !it.isRead }
                        binding.tvUnreadCount.text = if (unread > 0) "$unread unread" else "All read"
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
