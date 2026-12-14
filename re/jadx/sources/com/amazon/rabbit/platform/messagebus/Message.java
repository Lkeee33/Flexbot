package com.amazon.rabbit.platform.messagebus;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBus.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0010B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u0011B7\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010$\u001a\u00020\fHÆ\u0003JP\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/Message;", "", "topic", "", "payload", "Lcom/amazon/rabbit/platform/messagebus/MessagePayload;", MessageBusConstant.ATTRIBUTES, "Lcom/google/gson/JsonObject;", MessageBusConstant.MESSAGE_ID, MessageBusConstant.PUBLISH_TIMESTAMP, "", "configuration", "Lcom/amazon/rabbit/platform/messagebus/Configuration;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/platform/messagebus/Configuration;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;Lcom/google/gson/JsonObject;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;)V", "getTopic", "()Ljava/lang/String;", "getPayload", "()Lcom/amazon/rabbit/platform/messagebus/MessagePayload;", "getAttributes", "()Lcom/google/gson/JsonObject;", "getMessageId", "getPublishTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConfiguration", "()Lcom/amazon/rabbit/platform/messagebus/Configuration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/messagebus/MessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/rabbit/platform/messagebus/Configuration;)Lcom/amazon/rabbit/platform/messagebus/Message;", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Message {
    public static final int $stable = 8;
    private final JsonObject attributes;
    private final Configuration configuration;
    private final String messageId;
    private final MessagePayload payload;
    private final Long publishTimestamp;
    private final String topic;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Message(String topic, MessagePayload payload) {
        this(topic, payload, null, null, null, new Configuration(null, 1, 0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Message(String topic, MessagePayload payload, JsonObject jsonObject) {
        this(topic, payload, jsonObject, null, null, new Configuration(null, 1, 0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Message(String topic, MessagePayload payload, JsonObject jsonObject, String str) {
        this(topic, payload, jsonObject, str, null, new Configuration(null, 1, 0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Message(String topic, MessagePayload payload, JsonObject jsonObject, String str, Long l2) {
        this(topic, payload, jsonObject, str, l2, new Configuration(null, 1, 0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    public Message(String topic, MessagePayload payload, JsonObject jsonObject, String str, Long l2, Configuration configuration) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.topic = topic;
        this.payload = payload;
        this.attributes = jsonObject;
        this.messageId = str;
        this.publishTimestamp = l2;
        this.configuration = configuration;
    }

    public /* synthetic */ Message(String str, MessagePayload messagePayload, JsonObject jsonObject, String str2, Long l2, Configuration configuration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, messagePayload, (i2 & 4) != 0 ? null : jsonObject, str2, l2, configuration);
    }

    public static /* synthetic */ Message copy$default(Message message, String str, MessagePayload messagePayload, JsonObject jsonObject, String str2, Long l2, Configuration configuration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = message.topic;
        }
        if ((i2 & 2) != 0) {
            messagePayload = message.payload;
        }
        if ((i2 & 4) != 0) {
            jsonObject = message.attributes;
        }
        if ((i2 & 8) != 0) {
            str2 = message.messageId;
        }
        if ((i2 & 16) != 0) {
            l2 = message.publishTimestamp;
        }
        if ((i2 & 32) != 0) {
            configuration = message.configuration;
        }
        Long l3 = l2;
        Configuration configuration2 = configuration;
        return message.copy(str, messagePayload, jsonObject, str2, l3, configuration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MessagePayload getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getPublishTimestamp() {
        return this.publishTimestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final Message copy(String topic, MessagePayload payload, JsonObject attributes, String messageId, Long publishTimestamp, Configuration configuration) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new Message(topic, payload, attributes, messageId, publishTimestamp, configuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.topic, message.topic) && Intrinsics.areEqual(this.payload, message.payload) && Intrinsics.areEqual(this.attributes, message.attributes) && Intrinsics.areEqual(this.messageId, message.messageId) && Intrinsics.areEqual(this.publishTimestamp, message.publishTimestamp) && Intrinsics.areEqual(this.configuration, message.configuration);
    }

    public final JsonObject getAttributes() {
        return this.attributes;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final MessagePayload getPayload() {
        return this.payload;
    }

    public final Long getPublishTimestamp() {
        return this.publishTimestamp;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iHashCode = (this.payload.hashCode() + (this.topic.hashCode() * 31)) * 31;
        JsonObject jsonObject = this.attributes;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str = this.messageId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.publishTimestamp;
        return this.configuration.hashCode() + ((iHashCode3 + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "Message(topic=" + this.topic + ", payload=" + this.payload + ", attributes=" + this.attributes + ", messageId=" + this.messageId + ", publishTimestamp=" + this.publishTimestamp + ", configuration=" + this.configuration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
