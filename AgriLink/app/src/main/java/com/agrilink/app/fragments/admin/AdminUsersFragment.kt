package com.agrilink.app.fragments.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.AdminUserAdapter
import com.agrilink.app.databinding.FragmentAdminUsersBinding
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.UserViewModel

/**
 * AdminUsersFragment allows the administrator to view and manage all users.
 * Admins can suspend/un-suspend user accounts.
 */
class AdminUsersFragment : Fragment() {

    private var _binding: FragmentAdminUsersBinding? = null
    private val binding get() = _binding!!

    private val userViewModel: UserViewModel by viewModels()
    private lateinit var userAdapter: AdminUserAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminUsersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        userViewModel.loadAllUsers()
        observeUsers()
    }

    private fun setupRecyclerView() {
        userAdapter = AdminUserAdapter { user ->
            // Toggle suspension status
            val action = if (user.isSuspended) "Unsuspend" else "Suspend"
            AlertDialog.Builder(requireContext())
                .setTitle("$action User")
                .setMessage("$action ${user.fullName}?")
                .setPositiveButton(action) { _, _ ->
                    userViewModel.setUserSuspended(user.uid, !user.isSuspended)
                    userViewModel.loadAllUsers()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
        binding.rvUsers.apply {
            adapter = userAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeUsers() {
        userViewModel.allUsers.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    userAdapter.submitList(resource.data)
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
