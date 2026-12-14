package com.amazon.rabbit.android.communication.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationRecyclerViewItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/ConversationRecyclerViewItemType;", "", "typeVal", "", "<init>", "(Ljava/lang/String;II)V", "getTypeVal", "()I", "CONVERSATION", "STOP_HEADER", "Companion", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ConversationRecyclerViewItemType {
    CONVERSATION(1),
    STOP_HEADER(2);

    private final int typeVal;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ConversationRecyclerViewItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/ConversationRecyclerViewItemType$Companion;", "", "<init>", "()V", "getConversationRecyclerViewItemType", "", "viewItem", "Lcom/amazon/rabbit/android/communication/model/ConversationRecyclerViewItem;", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getConversationRecyclerViewItemType(ConversationRecyclerViewItem viewItem) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(viewItem, "viewItem");
            if (viewItem instanceof ConversationAdapted) {
                return ConversationRecyclerViewItemType.CONVERSATION.getTypeVal();
            }
            if (!(viewItem instanceof StopHeaderCurrentStop) && !(viewItem instanceof StopHeaderPreviousStop)) {
                throw new IllegalArgumentException("Cannot map viewItem: " + viewItem + " to a ConversationRecyclerViewItem.");
            }
            return ConversationRecyclerViewItemType.STOP_HEADER.getTypeVal();
        }
    }

    ConversationRecyclerViewItemType(int i2) {
        this.typeVal = i2;
    }

    public static EnumEntries<ConversationRecyclerViewItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeVal() {
        return this.typeVal;
    }
}
