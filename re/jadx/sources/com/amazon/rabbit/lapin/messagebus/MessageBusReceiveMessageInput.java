package com.amazon.rabbit.lapin.messagebus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LapinMessageBusPublishTaskHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/lapin/messagebus/MessageBusReceiveMessageInput;", "", "topic", "", "nonBlocking", "", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)V", "getTopic", "()Ljava/lang/String;", "getNonBlocking", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/amazon/rabbit/lapin/messagebus/MessageBusReceiveMessageInput;", "equals", "other", "hashCode", "", "toString", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageBusReceiveMessageInput {
    public static final int $stable = 0;
    private final Boolean nonBlocking;
    private final Long timeoutMs;
    private final String topic;

    public MessageBusReceiveMessageInput(String str, Boolean bool, Long l2) {
        this.topic = str;
        this.nonBlocking = bool;
        this.timeoutMs = l2;
    }

    public static /* synthetic */ MessageBusReceiveMessageInput copy$default(MessageBusReceiveMessageInput messageBusReceiveMessageInput, String str, Boolean bool, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messageBusReceiveMessageInput.topic;
        }
        if ((i2 & 2) != 0) {
            bool = messageBusReceiveMessageInput.nonBlocking;
        }
        if ((i2 & 4) != 0) {
            l2 = messageBusReceiveMessageInput.timeoutMs;
        }
        return messageBusReceiveMessageInput.copy(str, bool, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getNonBlocking() {
        return this.nonBlocking;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final MessageBusReceiveMessageInput copy(String topic, Boolean nonBlocking, Long timeoutMs) {
        return new MessageBusReceiveMessageInput(topic, nonBlocking, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageBusReceiveMessageInput)) {
            return false;
        }
        MessageBusReceiveMessageInput messageBusReceiveMessageInput = (MessageBusReceiveMessageInput) other;
        return Intrinsics.areEqual(this.topic, messageBusReceiveMessageInput.topic) && Intrinsics.areEqual(this.nonBlocking, messageBusReceiveMessageInput.nonBlocking) && Intrinsics.areEqual(this.timeoutMs, messageBusReceiveMessageInput.timeoutMs);
    }

    public final Boolean getNonBlocking() {
        return this.nonBlocking;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        String str = this.topic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.nonBlocking;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.timeoutMs;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        String str = this.topic;
        Boolean bool = this.nonBlocking;
        Long l2 = this.timeoutMs;
        StringBuilder sb = new StringBuilder("MessageBusReceiveMessageInput(topic=");
        sb.append(str);
        sb.append(", nonBlocking=");
        sb.append(bool);
        sb.append(", timeoutMs=");
        return j$a$$ExternalSyntheticOutline0.m(sb, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
