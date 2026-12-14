package com.amazon.rabbit.android.communication.model;

import com.amazon.rabbit.android.data.pcs.model.ChatType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationRecyclerViewItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/ConversationAdapted;", "Lcom/amazon/rabbit/android/communication/model/ConversationRecyclerViewItem;", "conversation", "Lcom/amazon/rabbit/android/communication/model/Conversation;", "<init>", "(Lcom/amazon/rabbit/android/communication/model/Conversation;)V", "getConversation", "()Lcom/amazon/rabbit/android/communication/model/Conversation;", "hasUnreadMessages", "", "getHasUnreadMessages", "()Z", "firstTextLine", "", "getFirstTextLine", "()Ljava/lang/String;", "secondTextLine", "getSecondTextLine", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ConversationAdapted extends ConversationRecyclerViewItem {
    private final Conversation conversation;
    private final String firstTextLine;
    private final boolean hasUnreadMessages;
    private final String secondTextLine;

    public ConversationAdapted(Conversation conversation) {
        String title;
        String previewMessageText;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.conversation = conversation;
        this.hasUnreadMessages = conversation.getHasUnreadMessages();
        boolean z2 = conversation.getType() == ChatType.CUSTOMER;
        if (z2) {
            title = conversation.getCustomerAddress();
        } else {
            if (z2) {
                throw new NoWhenBranchMatchedException();
            }
            title = conversation.getTitle();
        }
        this.firstTextLine = title;
        String previewMessageText2 = conversation.getPreviewMessageText();
        boolean z3 = previewMessageText2 == null || previewMessageText2.length() == 0;
        if (z3) {
            previewMessageText = conversation.getCustomerName();
        } else {
            if (z3) {
                throw new NoWhenBranchMatchedException();
            }
            previewMessageText = conversation.getPreviewMessageText();
        }
        this.secondTextLine = previewMessageText;
    }

    public final Conversation getConversation() {
        return this.conversation;
    }

    public final String getFirstTextLine() {
        return this.firstTextLine;
    }

    public final boolean getHasUnreadMessages() {
        return this.hasUnreadMessages;
    }

    public final String getSecondTextLine() {
        return this.secondTextLine;
    }
}
