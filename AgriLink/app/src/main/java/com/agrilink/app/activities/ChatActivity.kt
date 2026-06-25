package com.agrilink.app.activities

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.ChatAdapter
import com.agrilink.app.databinding.ActivityChatBinding
import com.agrilink.app.models.ChatMessage
import com.agrilink.app.models.ChatRoom
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.ChatViewModel
import com.agrilink.app.viewmodels.UserViewModel

/**
 * ChatActivity provides real-time messaging between a farmer and tractor owner.
 * Messages are stored in Firebase under Chats/{chatId}/messages.
 */
class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private val chatViewModel: ChatViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var chatAdapter: ChatAdapter
    private var chatId = ""
    private var receiverId = ""
    private var receiverName = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)
        receiverId = intent.getStringExtra(Constants.EXTRA_OWNER_ID) ?: ""
        receiverName = intent.getStringExtra("owner_name") ?: "Owner"
        val bookingId = intent.getStringExtra("booking_id") ?: ""

        setupToolbar()
        setupChatRecyclerView()
        setupChatRoom(bookingId)
        setupSendButton()
    }

    private fun setupToolbar() {
        binding.toolbar.title = receiverName
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupChatRecyclerView() {
        chatAdapter = ChatAdapter(prefManager.userId)
        binding.rvMessages.apply {
            adapter = chatAdapter
            layoutManager = LinearLayoutManager(this@ChatActivity).apply {
                stackFromEnd = true
            }
        }
    }

    /**
     * Creates or retrieves the chat room for this conversation.
     */
    private fun setupChatRoom(bookingId: String) {
        // Build the ChatRoom metadata
        val isFarmer = prefManager.isFarmer()
        val farmerId = if (isFarmer) prefManager.userId else receiverId
        val ownerId = if (isFarmer) receiverId else prefManager.userId

        val chatRoom = ChatRoom(
            farmerId = farmerId,
            ownerId = ownerId,
            bookingId = bookingId
        )
        chatViewModel.getOrCreateChatRoom(chatRoom)
        chatViewModel.chatRoomState.observe(this) { resource ->
            if (resource is Resource.Success) {
                chatId = resource.data
                observeMessages(chatId)
                chatViewModel.markMessagesRead(chatId, prefManager.userId)
            }
        }
    }

    /**
     * Listens for real-time message updates.
     */
    private fun observeMessages(chatId: String) {
        chatViewModel.getChatMessages(chatId).observe(this) { resource ->
            if (resource is Resource.Success) {
                chatAdapter.submitList(resource.data)
                // Auto-scroll to the latest message
                if (resource.data.isNotEmpty()) {
                    binding.rvMessages.scrollToPosition(resource.data.size - 1)
                }
            }
        }
    }

    private fun setupSendButton() {
        binding.btnSend.setOnClickListener {
            val messageText = binding.etMessage.trimText()
            if (messageText.isNotEmpty() && chatId.isNotEmpty()) {
                val message = ChatMessage(
                    senderId = prefManager.userId,
                    receiverId = receiverId,
                    message = messageText,
                    timestamp = System.currentTimeMillis()
                )
                chatViewModel.sendMessage(chatId, message)
                binding.etMessage.setText("")
            }
        }
    }
}
