package com.amazon.rabbit.lapin.messagebus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LapinMessageBusPublishTaskHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lapin/messagebus/MessageBusMessage;", "", "topic", "", "messageContent", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getTopic", "()Ljava/lang/String;", "getMessageContent", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageBusMessage {
    public static final int $stable = 8;
    private final JsonElement messageContent;
    private final String topic;

    public MessageBusMessage(String topic, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.messageContent = jsonElement;
    }

    public static /* synthetic */ MessageBusMessage copy$default(MessageBusMessage messageBusMessage, String str, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messageBusMessage.topic;
        }
        if ((i2 & 2) != 0) {
            jsonElement = messageBusMessage.messageContent;
        }
        return messageBusMessage.copy(str, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getMessageContent() {
        return this.messageContent;
    }

    public final MessageBusMessage copy(String topic, JsonElement messageContent) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        return new MessageBusMessage(topic, messageContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageBusMessage)) {
            return false;
        }
        MessageBusMessage messageBusMessage = (MessageBusMessage) other;
        return Intrinsics.areEqual(this.topic, messageBusMessage.topic) && Intrinsics.areEqual(this.messageContent, messageBusMessage.messageContent);
    }

    public final JsonElement getMessageContent() {
        return this.messageContent;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        JsonElement jsonElement = this.messageContent;
        return iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode());
    }

    public String toString() {
        return "MessageBusMessage(topic=" + this.topic + ", messageContent=" + this.messageContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
