package com.agrilink.app.adapters;

/**
 * BookingAdapter is shared between farmer and owner views.
 * Shows different action buttons depending on the role (isFarmerView).
 *
 * Status color coding:
 *  Pending     → Yellow
 *  Accepted    → Blue
 *  In Progress → Orange
 *  Completed   → Green
 *  Cancelled   → Red
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0018\u0019B\u00b5\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/agrilink/app/adapters/BookingAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/agrilink/app/models/Booking;", "Lcom/agrilink/app/adapters/BookingAdapter$BookingViewHolder;", "isFarmerView", "", "onCancelClick", "Lkotlin/Function1;", "", "onRateClick", "onAcceptClick", "onRejectClick", "onStartClick", "onCompleteClick", "onChatClick", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "BookingDiffCallback", "BookingViewHolder", "app_release"})
public final class BookingAdapter extends androidx.recyclerview.widget.ListAdapter<com.agrilink.app.models.Booking, com.agrilink.app.adapters.BookingAdapter.BookingViewHolder> {
    private final boolean isFarmerView = false;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onCancelClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onRateClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onAcceptClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onRejectClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onStartClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onCompleteClick = null;
    @org.jetbrains.annotations.Nullable()
    private final kotlin.jvm.functions.Function1<com.agrilink.app.models.Booking, kotlin.Unit> onChatClick = null;
    
    public BookingAdapter(boolean isFarmerView, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onCancelClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onRateClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onAcceptClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onRejectClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onStartClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onCompleteClick, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super com.agrilink.app.models.Booking, kotlin.Unit> onChatClick) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.agrilink.app.adapters.BookingAdapter.BookingViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.adapters.BookingAdapter.BookingViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/agrilink/app/adapters/BookingAdapter$BookingDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/agrilink/app/models/Booking;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_release"})
    public static final class BookingDiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.agrilink.app.models.Booking> {
        
        public BookingDiffCallback() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking oldItem, @org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking newItem) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking oldItem, @org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking newItem) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/agrilink/app/adapters/BookingAdapter$BookingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/agrilink/app/databinding/ItemBookingBinding;", "(Lcom/agrilink/app/adapters/BookingAdapter;Lcom/agrilink/app/databinding/ItemBookingBinding;)V", "bind", "", "booking", "Lcom/agrilink/app/models/Booking;", "setupActionButtons", "app_release"})
    public final class BookingViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.agrilink.app.databinding.ItemBookingBinding binding = null;
        
        public BookingViewHolder(@org.jetbrains.annotations.NotNull()
        com.agrilink.app.databinding.ItemBookingBinding binding) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking booking) {
        }
        
        /**
         * Shows/hides action buttons based on role and booking status.
         */
        private final void setupActionButtons(com.agrilink.app.models.Booking booking) {
        }
    }
}