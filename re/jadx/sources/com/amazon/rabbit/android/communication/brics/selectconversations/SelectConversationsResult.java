package com.amazon.rabbit.android.communication.brics.selectconversations;

import com.amazon.rabbit.android.communication.model.Conversation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectConversationsContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult;", "", "<init>", "()V", "SelectedConversation", "RefreshConversation", "ShowHelp", "ReloadConversation", "UpdateUnreadBadge", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SelectConversationsResult {

    /* JADX INFO: compiled from: SelectConversationsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult$RefreshConversation;", "", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshConversation {
        public static final RefreshConversation INSTANCE = new RefreshConversation();

        private RefreshConversation() {
        }
    }

    /* JADX INFO: compiled from: SelectConversationsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult$ReloadConversation;", "", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadConversation {
        public static final ReloadConversation INSTANCE = new ReloadConversation();

        private ReloadConversation() {
        }
    }

    /* JADX INFO: compiled from: SelectConversationsContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult$SelectedConversation;", "", "selectedConversation", "Lcom/amazon/rabbit/android/communication/model/Conversation;", "<init>", "(Lcom/amazon/rabbit/android/communication/model/Conversation;)V", "getSelectedConversation", "()Lcom/amazon/rabbit/android/communication/model/Conversation;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectedConversation {
        private final Conversation selectedConversation;

        public SelectedConversation(Conversation selectedConversation) {
            Intrinsics.checkNotNullParameter(selectedConversation, "selectedConversation");
            this.selectedConversation = selectedConversation;
        }

        public static /* synthetic */ SelectedConversation copy$default(SelectedConversation selectedConversation, Conversation conversation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                conversation = selectedConversation.selectedConversation;
            }
            return selectedConversation.copy(conversation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Conversation getSelectedConversation() {
            return this.selectedConversation;
        }

        public final SelectedConversation copy(Conversation selectedConversation) {
            Intrinsics.checkNotNullParameter(selectedConversation, "selectedConversation");
            return new SelectedConversation(selectedConversation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedConversation) && Intrinsics.areEqual(this.selectedConversation, ((SelectedConversation) other).selectedConversation);
        }

        public final Conversation getSelectedConversation() {
            return this.selectedConversation;
        }

        public int hashCode() {
            return this.selectedConversation.hashCode();
        }

        public String toString() {
            return "SelectedConversation(selectedConversation=" + this.selectedConversation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectConversationsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult$ShowHelp;", "", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowHelp {
        public static final ShowHelp INSTANCE = new ShowHelp();

        private ShowHelp() {
        }
    }

    /* JADX INFO: compiled from: SelectConversationsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsResult$UpdateUnreadBadge;", "", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateUnreadBadge {
        public static final UpdateUnreadBadge INSTANCE = new UpdateUnreadBadge();

        private UpdateUnreadBadge() {
        }
    }
}
