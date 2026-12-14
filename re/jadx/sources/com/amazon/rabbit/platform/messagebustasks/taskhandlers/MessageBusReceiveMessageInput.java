package com.amazon.rabbit.platform.messagebustasks.taskhandlers;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusReceiveTaskHandler.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/messagebustasks/taskhandlers/MessageBusReceiveMessageInput;", "", "topic", "", "nonBlocking", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getTopic", "()Ljava/lang/String;", "getNonBlocking", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/platform/messagebustasks/taskhandlers/MessageBusReceiveMessageInput;", "equals", "other", "hashCode", "", "toString", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageBusReceiveMessageInput {
    private final Boolean nonBlocking;
    private final String topic;

    public MessageBusReceiveMessageInput(String str, Boolean bool) {
        this.topic = str;
        this.nonBlocking = bool;
    }

    public static /* synthetic */ MessageBusReceiveMessageInput copy$default(MessageBusReceiveMessageInput messageBusReceiveMessageInput, String str, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messageBusReceiveMessageInput.topic;
        }
        if ((i2 & 2) != 0) {
            bool = messageBusReceiveMessageInput.nonBlocking;
        }
        return messageBusReceiveMessageInput.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getNonBlocking() {
        return this.nonBlocking;
    }

    public final MessageBusReceiveMessageInput copy(String topic, Boolean nonBlocking) {
        return new MessageBusReceiveMessageInput(topic, nonBlocking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageBusReceiveMessageInput)) {
            return false;
        }
        MessageBusReceiveMessageInput messageBusReceiveMessageInput = (MessageBusReceiveMessageInput) other;
        return Intrinsics.areEqual(this.topic, messageBusReceiveMessageInput.topic) && Intrinsics.areEqual(this.nonBlocking, messageBusReceiveMessageInput.nonBlocking);
    }

    public final Boolean getNonBlocking() {
        return this.nonBlocking;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        String str = this.topic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.nonBlocking;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "MessageBusReceiveMessageInput(topic=" + this.topic + ", nonBlocking=" + this.nonBlocking + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
