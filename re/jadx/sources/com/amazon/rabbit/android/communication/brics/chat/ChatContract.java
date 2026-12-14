package com.amazon.rabbit.android.communication.brics.chat;

import com.amazon.rabbit.android.communication.model.Conversation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatContract;", "", "conversation", "Lcom/amazon/rabbit/android/communication/model/Conversation;", "country", "", "<init>", "(Lcom/amazon/rabbit/android/communication/model/Conversation;Ljava/lang/String;)V", "getConversation$RabbitCommunication_android_release", "()Lcom/amazon/rabbit/android/communication/model/Conversation;", "getCountry$RabbitCommunication_android_release", "()Ljava/lang/String;", "component1", "component1$RabbitCommunication_android_release", "component2", "component2$RabbitCommunication_android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChatContract {
    private final Conversation conversation;
    private final String country;

    public ChatContract(Conversation conversation, String country) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(country, "country");
        this.conversation = conversation;
        this.country = country;
    }

    public static /* synthetic */ ChatContract copy$default(ChatContract chatContract, Conversation conversation, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            conversation = chatContract.conversation;
        }
        if ((i2 & 2) != 0) {
            str = chatContract.country;
        }
        return chatContract.copy(conversation, str);
    }

    /* JADX INFO: renamed from: component1$RabbitCommunication_android_release, reason: from getter */
    public final Conversation getConversation() {
        return this.conversation;
    }

    /* JADX INFO: renamed from: component2$RabbitCommunication_android_release, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    public final ChatContract copy(Conversation conversation, String country) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(country, "country");
        return new ChatContract(conversation, country);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatContract)) {
            return false;
        }
        ChatContract chatContract = (ChatContract) other;
        return Intrinsics.areEqual(this.conversation, chatContract.conversation) && Intrinsics.areEqual(this.country, chatContract.country);
    }

    public final Conversation getConversation$RabbitCommunication_android_release() {
        return this.conversation;
    }

    public final String getCountry$RabbitCommunication_android_release() {
        return this.country;
    }

    public int hashCode() {
        return this.country.hashCode() + (this.conversation.hashCode() * 31);
    }

    public String toString() {
        return "ChatContract(conversation=" + this.conversation + ", country=" + this.country + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
