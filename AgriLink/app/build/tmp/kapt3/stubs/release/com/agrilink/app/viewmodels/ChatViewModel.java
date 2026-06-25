package com.agrilink.app.viewmodels;

/**
 * ChatViewModel manages real-time chat between farmers and tractor owners.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00050\f2\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J(\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00120\u00050\f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bJ\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006J\u0016\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006 "}, d2 = {"Lcom/agrilink/app/viewmodels/ChatViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_chatRoomState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "", "_sendMessageState", "", "chatRepository", "Lcom/agrilink/app/repositories/ChatRepository;", "chatRoomState", "Landroidx/lifecycle/LiveData;", "getChatRoomState", "()Landroidx/lifecycle/LiveData;", "sendMessageState", "getSendMessageState", "getChatMessages", "", "Lcom/agrilink/app/models/ChatMessage;", "chatId", "getOrCreateChatRoom", "", "chatRoom", "Lcom/agrilink/app/models/ChatRoom;", "getUserChatRooms", "userId", "isFarmer", "markMessagesRead", "currentUserId", "sendMessage", "message", "app_release"})
public final class ChatViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.ChatRepository chatRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.String>> _chatRoomState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> chatRoomState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _sendMessageState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> sendMessageState = null;
    
    public ChatViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> getChatRoomState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getSendMessageState() {
        return null;
    }
    
    /**
     * Gets or creates a chat room for a booking.
     */
    public final void getOrCreateChatRoom(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.ChatRoom chatRoom) {
    }
    
    /**
     * Sends a message in the chat.
     */
    public final void sendMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId, @org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.ChatMessage message) {
    }
    
    /**
     * Returns a real-time stream of messages for a chat room.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.ChatMessage>>> getChatMessages(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId) {
        return null;
    }
    
    /**
     * Returns a real-time stream of chat rooms for a user.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.ChatRoom>>> getUserChatRooms(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, boolean isFarmer) {
        return null;
    }
    
    /**
     * Marks messages in a chat room as read.
     */
    public final void markMessagesRead(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId, @org.jetbrains.annotations.NotNull()
    java.lang.String currentUserId) {
    }
}