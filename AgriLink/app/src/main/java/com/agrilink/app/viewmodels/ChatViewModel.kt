package com.agrilink.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.ChatMessage
import com.agrilink.app.models.ChatRoom
import com.agrilink.app.repositories.ChatRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * ChatViewModel manages real-time chat between farmers and tractor owners.
 */
class ChatViewModel : ViewModel() {

    private val chatRepository = ChatRepository()

    private val _chatRoomState = MutableLiveData<Resource<String>>()
    val chatRoomState: LiveData<Resource<String>> = _chatRoomState

    private val _sendMessageState = MutableLiveData<Resource<Boolean>>()
    val sendMessageState: LiveData<Resource<Boolean>> = _sendMessageState

    /**
     * Gets or creates a chat room for a booking.
     */
    fun getOrCreateChatRoom(chatRoom: ChatRoom) {
        _chatRoomState.value = Resource.Loading
        viewModelScope.launch {
            _chatRoomState.value = chatRepository.getOrCreateChatRoom(chatRoom)
        }
    }

    /**
     * Sends a message in the chat.
     */
    fun sendMessage(chatId: String, message: ChatMessage) {
        viewModelScope.launch {
            chatRepository.sendMessage(chatId, message)
        }
    }

    /**
     * Returns a real-time stream of messages for a chat room.
     */
    fun getChatMessages(chatId: String) =
        chatRepository.getChatMessages(chatId).asLiveData()

    /**
     * Returns a real-time stream of chat rooms for a user.
     */
    fun getUserChatRooms(userId: String, isFarmer: Boolean) =
        chatRepository.getUserChatRooms(userId, isFarmer).asLiveData()

    /**
     * Marks messages in a chat room as read.
     */
    fun markMessagesRead(chatId: String, currentUserId: String) {
        viewModelScope.launch {
            chatRepository.markMessagesRead(chatId, currentUserId)
        }
    }
}
