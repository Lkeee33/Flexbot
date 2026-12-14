package com.amazon.rabbit.android.communication.brics.selectconversations;

import com.amazon.rabbit.android.communication.model.Conversation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectConversationsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "", "<init>", "()V", "ShowConversation", "ShowHelp", "ReloadList", "RefreshList", "UpdateUnreadBadge", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$RefreshList;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ReloadList;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ShowConversation;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ShowHelp;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$UpdateUnreadBadge;", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectConversationsCommand {

    /* JADX INFO: compiled from: SelectConversationsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$RefreshList;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshList extends SelectConversationsCommand {
        public static final RefreshList INSTANCE = new RefreshList();

        private RefreshList() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectConversationsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ReloadList;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadList extends SelectConversationsCommand {
        public static final ReloadList INSTANCE = new ReloadList();

        private ReloadList() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectConversationsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ShowConversation;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "conversationSelected", "Lcom/amazon/rabbit/android/communication/model/Conversation;", "<init>", "(Lcom/amazon/rabbit/android/communication/model/Conversation;)V", "getConversationSelected$RabbitCommunication_android_release", "()Lcom/amazon/rabbit/android/communication/model/Conversation;", "component1", "component1$RabbitCommunication_android_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowConversation extends SelectConversationsCommand {
        private final Conversation conversationSelected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowConversation(Conversation conversationSelected) {
            super(null);
            Intrinsics.checkNotNullParameter(conversationSelected, "conversationSelected");
            this.conversationSelected = conversationSelected;
        }

        public static /* synthetic */ ShowConversation copy$default(ShowConversation showConversation, Conversation conversation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                conversation = showConversation.conversationSelected;
            }
            return showConversation.copy(conversation);
        }

        /* JADX INFO: renamed from: component1$RabbitCommunication_android_release, reason: from getter */
        public final Conversation getConversationSelected() {
            return this.conversationSelected;
        }

        public final ShowConversation copy(Conversation conversationSelected) {
            Intrinsics.checkNotNullParameter(conversationSelected, "conversationSelected");
            return new ShowConversation(conversationSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowConversation) && Intrinsics.areEqual(this.conversationSelected, ((ShowConversation) other).conversationSelected);
        }

        public final Conversation getConversationSelected$RabbitCommunication_android_release() {
            return this.conversationSelected;
        }

        public int hashCode() {
            return this.conversationSelected.hashCode();
        }

        public String toString() {
            return "ShowConversation(conversationSelected=" + this.conversationSelected + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectConversationsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$ShowHelp;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowHelp extends SelectConversationsCommand {
        public static final ShowHelp INSTANCE = new ShowHelp();

        private ShowHelp() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectConversationsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand$UpdateUnreadBadge;", "Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateUnreadBadge extends SelectConversationsCommand {
        public static final UpdateUnreadBadge INSTANCE = new UpdateUnreadBadge();

        private UpdateUnreadBadge() {
            super(null);
        }
    }

    private SelectConversationsCommand() {
    }

    public /* synthetic */ SelectConversationsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
