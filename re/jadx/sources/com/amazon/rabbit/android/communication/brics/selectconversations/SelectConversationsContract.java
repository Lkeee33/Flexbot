package com.amazon.rabbit.android.communication.brics.selectconversations;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.communication.model.ConversationRecyclerViewItem;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectConversationsContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsContract;", "", "conversationsRecyclerViewItems", "", "Lcom/amazon/rabbit/android/communication/model/ConversationRecyclerViewItem;", "<init>", "(Ljava/util/List;)V", "getConversationsRecyclerViewItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectConversationsContract {
    private final List<ConversationRecyclerViewItem> conversationsRecyclerViewItems;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectConversationsContract(List<? extends ConversationRecyclerViewItem> conversationsRecyclerViewItems) {
        Intrinsics.checkNotNullParameter(conversationsRecyclerViewItems, "conversationsRecyclerViewItems");
        this.conversationsRecyclerViewItems = conversationsRecyclerViewItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectConversationsContract copy$default(SelectConversationsContract selectConversationsContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = selectConversationsContract.conversationsRecyclerViewItems;
        }
        return selectConversationsContract.copy(list);
    }

    public final List<ConversationRecyclerViewItem> component1() {
        return this.conversationsRecyclerViewItems;
    }

    public final SelectConversationsContract copy(List<? extends ConversationRecyclerViewItem> conversationsRecyclerViewItems) {
        Intrinsics.checkNotNullParameter(conversationsRecyclerViewItems, "conversationsRecyclerViewItems");
        return new SelectConversationsContract(conversationsRecyclerViewItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectConversationsContract) && Intrinsics.areEqual(this.conversationsRecyclerViewItems, ((SelectConversationsContract) other).conversationsRecyclerViewItems);
    }

    public final List<ConversationRecyclerViewItem> getConversationsRecyclerViewItems() {
        return this.conversationsRecyclerViewItems;
    }

    public int hashCode() {
        return this.conversationsRecyclerViewItems.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("SelectConversationsContract(conversationsRecyclerViewItems=", CrashDetailKeys.CLOSED_PARENTHESIS, this.conversationsRecyclerViewItems);
    }
}
