package com.amazon.majixplatform.messageBus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0010B-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u0011B7\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u0012B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\r\u0010\u0015J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010'\u001a\u00020\fHÆ\u0003JP\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessage;", "", "topic", "", "payload", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", MessageBusConstant.ATTRIBUTES, "Lcom/google/gson/JsonObject;", MessageBusConstant.MESSAGE_ID, MessageBusConstant.PUBLISH_TIMESTAMP, "", "configuration", "Lcom/amazon/majixplatform/messageBus/MajixConfiguration;", "<init>", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/majixplatform/messageBus/MajixConfiguration;)V", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;)V", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/google/gson/JsonObject;)V", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;)V", "compression", "Lcom/amazon/majixplatform/messageBus/MajixCompression;", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/amazon/majixplatform/messageBus/MajixCompression;)V", "getTopic", "()Ljava/lang/String;", "getPayload", "()Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "getAttributes", "()Lcom/google/gson/JsonObject;", "getMessageId", "getPublishTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConfiguration", "()Lcom/amazon/majixplatform/messageBus/MajixConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Lcom/amazon/majixplatform/messageBus/MajixConfiguration;)Lcom/amazon/majixplatform/messageBus/MajixMessage;", "equals", "", "other", "hashCode", "", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MajixMessage {
    private final JsonObject attributes;
    private final MajixConfiguration configuration;
    private final String messageId;
    private final MajixMessagePayload payload;
    private final Long publishTimestamp;
    private final String topic;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MajixMessage(String topic, MajixMessagePayload payload) {
        this(topic, payload, null, null, null, new MajixConfiguration(null, 1, null));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MajixMessage(String topic, MajixMessagePayload payload, MajixCompression compression) {
        this(topic, payload, null, null, null, new MajixConfiguration(new MajixClaimCheckConfig(false, null, compression, 3, null)));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(compression, "compression");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MajixMessage(String topic, MajixMessagePayload payload, JsonObject jsonObject) {
        this(topic, payload, jsonObject, null, null, new MajixConfiguration(null, 1, null));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MajixMessage(String topic, MajixMessagePayload payload, JsonObject jsonObject, String str) {
        this(topic, payload, jsonObject, str, null, new MajixConfiguration(null, 1, null));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MajixMessage(String topic, MajixMessagePayload payload, JsonObject jsonObject, String str, Long l2) {
        this(topic, payload, jsonObject, str, l2, new MajixConfiguration(null, 1, null));
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
    }

    public MajixMessage(String topic, MajixMessagePayload payload, JsonObject jsonObject, String str, Long l2, MajixConfiguration configuration) {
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

    public /* synthetic */ MajixMessage(String str, MajixMessagePayload majixMessagePayload, JsonObject jsonObject, String str2, Long l2, MajixConfiguration majixConfiguration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, majixMessagePayload, (i2 & 4) != 0 ? null : jsonObject, str2, l2, majixConfiguration);
    }

    public static /* synthetic */ MajixMessage copy$default(MajixMessage majixMessage, String str, MajixMessagePayload majixMessagePayload, JsonObject jsonObject, String str2, Long l2, MajixConfiguration majixConfiguration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = majixMessage.topic;
        }
        if ((i2 & 2) != 0) {
            majixMessagePayload = majixMessage.payload;
        }
        if ((i2 & 4) != 0) {
            jsonObject = majixMessage.attributes;
        }
        if ((i2 & 8) != 0) {
            str2 = majixMessage.messageId;
        }
        if ((i2 & 16) != 0) {
            l2 = majixMessage.publishTimestamp;
        }
        if ((i2 & 32) != 0) {
            majixConfiguration = majixMessage.configuration;
        }
        Long l3 = l2;
        MajixConfiguration majixConfiguration2 = majixConfiguration;
        return majixMessage.copy(str, majixMessagePayload, jsonObject, str2, l3, majixConfiguration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MajixMessagePayload getPayload() {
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
    public final MajixConfiguration getConfiguration() {
        return this.configuration;
    }

    public final MajixMessage copy(String topic, MajixMessagePayload payload, JsonObject attributes, String messageId, Long publishTimestamp, MajixConfiguration configuration) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new MajixMessage(topic, payload, attributes, messageId, publishTimestamp, configuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MajixMessage)) {
            return false;
        }
        MajixMessage majixMessage = (MajixMessage) other;
        return Intrinsics.areEqual(this.topic, majixMessage.topic) && Intrinsics.areEqual(this.payload, majixMessage.payload) && Intrinsics.areEqual(this.attributes, majixMessage.attributes) && Intrinsics.areEqual(this.messageId, majixMessage.messageId) && Intrinsics.areEqual(this.publishTimestamp, majixMessage.publishTimestamp) && Intrinsics.areEqual(this.configuration, majixMessage.configuration);
    }

    public final JsonObject getAttributes() {
        return this.attributes;
    }

    public final MajixConfiguration getConfiguration() {
        return this.configuration;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final MajixMessagePayload getPayload() {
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
        return "MajixMessage(topic=" + this.topic + ", payload=" + this.payload + ", attributes=" + this.attributes + ", messageId=" + this.messageId + ", publishTimestamp=" + this.publishTimestamp + ", configuration=" + this.configuration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
