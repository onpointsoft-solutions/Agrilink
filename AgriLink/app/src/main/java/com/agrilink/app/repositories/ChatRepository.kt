package com.agrilink.app.repositories

import com.agrilink.app.models.ChatMessage
import com.agrilink.app.models.ChatRoom
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * ChatRepository handles real-time chat between farmers and tractor owners.
 * Messages are stored under Chats/{chatId}/messages/{messageId}.
 */
class ChatRepository {

    private val database = FirebaseDatabase.getInstance().reference

    /**
     * Creates or retrieves a chat room for a booking.
     * Chat rooms are identified by booking ID.
     */
    suspend fun getOrCreateChatRoom(chatRoom: ChatRoom): Resource<String> {
        return try {
            val chatId = "chat_${chatRoom.bookingId}"
            val existing = database.child(Constants.DB_CHAT_ROOMS).child(chatId).get().await()

            if (!existing.exists()) {
                val newRoom = chatRoom.copy(chatId = chatId)
                database.child(Constants.DB_CHAT_ROOMS).child(chatId).setValue(newRoom).await()
            }
            Resource.Success(chatId)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to create chat room")
        }
    }

    /**
     * Sends a message in a chat room.
     */
    suspend fun sendMessage(chatId: String, message: ChatMessage): Resource<Boolean> {
        return try {
            val messageId = database.child(Constants.DB_CHATS).child(chatId)
                .child("messages").push().key
                ?: return Resource.Error("Failed to generate message ID")

            val newMessage = message.copy(messageId = messageId)
            database.child(Constants.DB_CHATS).child(chatId)
                .child("messages").child(messageId).setValue(newMessage).await()

            // Update last message in chat room metadata
            val updates = mapOf(
                "lastMessage" to message.message,
                "lastMessageTime" to message.timestamp
            )
            database.child(Constants.DB_CHAT_ROOMS).child(chatId).updateChildren(updates).await()

            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to send message")
        }
    }

    /**
     * Real-time listener for messages in a chat room.
     */
    fun getChatMessages(chatId: String): Flow<Resource<List<ChatMessage>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val messages = snapshot.children
                    .mapNotNull { it.getValue(ChatMessage::class.java) }
                    .sortedBy { it.timestamp }
                trySend(Resource.Success(messages))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_CHATS).child(chatId).child("messages")
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Fetches all chat rooms for a user (farmer or owner).
     */
    fun getUserChatRooms(userId: String, isFarmer: Boolean): Flow<Resource<List<ChatRoom>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val rooms = snapshot.children
                    .mapNotNull { it.getValue(ChatRoom::class.java) }
                    .filter { room ->
                        if (isFarmer) room.farmerId == userId
                        else room.ownerId == userId
                    }
                    .sortedByDescending { it.lastMessageTime }
                trySend(Resource.Success(rooms))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_CHAT_ROOMS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Marks all messages from the other party as read.
     */
    suspend fun markMessagesRead(chatId: String, currentUserId: String): Resource<Boolean> {
        return try {
            val snapshot = database.child(Constants.DB_CHATS).child(chatId)
                .child("messages").get().await()
            snapshot.children.forEach { child ->
                val msg = child.getValue(ChatMessage::class.java)
                if (msg != null && msg.senderId != currentUserId && !msg.isRead) {
                    child.ref.child("isRead").setValue(true)
                }
            }
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to mark messages as read")
        }
    }
}
