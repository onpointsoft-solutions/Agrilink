package com.agrilink.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.Notification
import com.agrilink.app.repositories.NotificationRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * NotificationViewModel manages in-app notifications for all users.
 */
class NotificationViewModel : ViewModel() {

    private val notificationRepository = NotificationRepository()

    private val _sendState = MutableLiveData<Resource<Boolean>>()
    val sendState: LiveData<Resource<Boolean>> = _sendState

    private val _unreadCount = MutableLiveData<Int>()
    val unreadCount: LiveData<Int> = _unreadCount

    /**
     * Returns a real-time LiveData stream of notifications for a user.
     */
    fun getUserNotifications(userId: String) =
        notificationRepository.getUserNotifications(userId).asLiveData()

    /**
     * Sends an in-app notification to a user.
     */
    fun sendNotification(notification: Notification) {
        viewModelScope.launch {
            notificationRepository.sendNotification(notification)
        }
    }

    /**
     * Marks a single notification as read.
     */
    fun markAsRead(userId: String, notificationId: String) {
        viewModelScope.launch {
            notificationRepository.markAsRead(userId, notificationId)
        }
    }

    /**
     * Marks all notifications for the user as read.
     */
    fun markAllAsRead(userId: String) {
        viewModelScope.launch {
            notificationRepository.markAllAsRead(userId)
        }
    }

    /**
     * Deletes a specific notification.
     */
    fun deleteNotification(userId: String, notificationId: String) {
        viewModelScope.launch {
            notificationRepository.deleteNotification(userId, notificationId)
        }
    }

    /**
     * Loads the unread notification count for badge display.
     */
    fun loadUnreadCount(userId: String) {
        viewModelScope.launch {
            _unreadCount.value = notificationRepository.getUnreadCount(userId)
        }
    }
}
