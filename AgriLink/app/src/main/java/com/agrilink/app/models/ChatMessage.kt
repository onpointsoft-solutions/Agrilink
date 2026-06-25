package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * ChatMessage model for real-time chat between farmer and owner.
 */
@Parcelize
data class ChatMessage(
    val messageId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val receiverId: String = "",
    val bookingId: String = "",
    val message: String = "",
    val messageType: String = "text",   // text, image
    val imageUrl: String = "",
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
) : Parcelable

/**
 * Chat room model that holds metadata about a conversation.
 */
@Parcelize
data class ChatRoom(
    val chatId: String = "",
    val farmerId: String = "",
    val farmerName: String = "",
    val farmerImage: String = "",
    val ownerId: String = "",
    val ownerName: String = "",
    val ownerImage: String = "",
    val bookingId: String = "",
    val lastMessage: String = "",
    val lastMessageTime: Long = 0L,
    val unreadCount: Int = 0
) : Parcelable
