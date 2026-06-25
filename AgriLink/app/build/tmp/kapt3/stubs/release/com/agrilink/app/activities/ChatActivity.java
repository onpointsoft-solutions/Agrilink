package com.agrilink.app.activities;

/**
 * ChatActivity provides real-time messaging between a farmer and tractor owner.
 * Messages are stored in Firebase under Chats/{chatId}/messages.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\bH\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\""}, d2 = {"Lcom/agrilink/app/activities/ChatActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityChatBinding;", "chatAdapter", "Lcom/agrilink/app/adapters/ChatAdapter;", "chatId", "", "chatViewModel", "Lcom/agrilink/app/viewmodels/ChatViewModel;", "getChatViewModel", "()Lcom/agrilink/app/viewmodels/ChatViewModel;", "chatViewModel$delegate", "Lkotlin/Lazy;", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "receiverId", "receiverName", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "observeMessages", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupChatRecyclerView", "setupChatRoom", "bookingId", "setupSendButton", "setupToolbar", "app_release"})
public final class ChatActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityChatBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy chatViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.adapters.ChatAdapter chatAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String chatId = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String receiverId = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String receiverName = "";
    
    public ChatActivity() {
        super();
    }
    
    private final com.agrilink.app.viewmodels.ChatViewModel getChatViewModel() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.UserViewModel getUserViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupChatRecyclerView() {
    }
    
    /**
     * Creates or retrieves the chat room for this conversation.
     */
    private final void setupChatRoom(java.lang.String bookingId) {
    }
    
    /**
     * Listens for real-time message updates.
     */
    private final void observeMessages(java.lang.String chatId) {
    }
    
    private final void setupSendButton() {
    }
}