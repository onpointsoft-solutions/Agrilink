package com.agrilink.app.repositories;

/**
 * ChatRepository handles real-time chat between farmers and tractor owners.
 * Messages are stored under Chats/{chatId}/messages/{messageId}.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b0\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/agrilink/app/repositories/ChatRepository;", "", "()V", "database", "Lcom/google/firebase/database/DatabaseReference;", "getChatMessages", "Lkotlinx/coroutines/flow/Flow;", "Lcom/agrilink/app/utils/Resource;", "", "Lcom/agrilink/app/models/ChatMessage;", "chatId", "", "getOrCreateChatRoom", "chatRoom", "Lcom/agrilink/app/models/ChatRoom;", "(Lcom/agrilink/app/models/ChatRoom;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserChatRooms", "userId", "isFarmer", "", "markMessagesRead", "currentUserId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "message", "(Ljava/lang/String;Lcom/agrilink/app/models/ChatMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class ChatRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.DatabaseReference database = null;
    
    public ChatRepository() {
        super();
    }
    
    /**
     * Creates or retrieves a chat room for a booking.
     * Chat rooms are identified by booking ID.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOrCreateChatRoom(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.ChatRoom chatRoom, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Sends a message in a chat room.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object sendMessage(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId, @org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.ChatMessage message, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Real-time listener for messages in a chat room.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.ChatMessage>>> getChatMessages(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId) {
        return null;
    }
    
    /**
     * Fetches all chat rooms for a user (farmer or owner).
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.ChatRoom>>> getUserChatRooms(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, boolean isFarmer) {
        return null;
    }
    
    /**
     * Marks all messages from the other party as read.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markMessagesRead(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId, @org.jetbrains.annotations.NotNull()
    java.lang.String currentUserId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
}