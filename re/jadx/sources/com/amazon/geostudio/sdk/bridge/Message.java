package com.amazon.geostudio.sdk.bridge;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Message.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0001:Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010&J\u0084\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&¨\u0006;"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Message;", "", "id", "", "type", "Lcom/amazon/geostudio/sdk/bridge/MessageType;", "origin", TypedValues.AttributesType.S_TARGET, "action", "callbackId", "error", "Lcom/amazon/geostudio/sdk/bridge/MessageError;", "payload", "Lcom/google/gson/JsonElement;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "version", "", "timeoutMs", "<init>", "(Ljava/lang/String;Lcom/amazon/geostudio/sdk/bridge/MessageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geostudio/sdk/bridge/MessageError;Lcom/google/gson/JsonElement;JILjava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/amazon/geostudio/sdk/bridge/MessageType;", "getOrigin", "getTarget", "getAction", "getCallbackId", "getError", "()Lcom/amazon/geostudio/sdk/bridge/MessageError;", "getPayload", "()Lcom/google/gson/JsonElement;", "getTimestamp", "()J", "getVersion", "()I", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lcom/amazon/geostudio/sdk/bridge/MessageType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geostudio/sdk/bridge/MessageError;Lcom/google/gson/JsonElement;JILjava/lang/Long;)Lcom/amazon/geostudio/sdk/bridge/Message;", "equals", "", "other", "hashCode", "toString", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Message {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("__action")
    private final String action;

    @SerializedName("__callbackId")
    private final String callbackId;

    @SerializedName("__error")
    private final MessageError error;

    @SerializedName("__id")
    private final String id;

    @SerializedName("__origin")
    private final String origin;

    @SerializedName("__payload")
    private final JsonElement payload;

    @SerializedName("__target")
    private final String target;

    @SerializedName("__timeout_ms")
    private final Long timeoutMs;

    @SerializedName("__timestamp")
    private final long timestamp;

    @SerializedName("__type")
    private final MessageType type;

    @SerializedName("__version")
    private final int version;

    /* JADX INFO: compiled from: Message.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J*\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\u0013"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Message$Companion;", "", "<init>", "()V", "request", "Lcom/amazon/geostudio/sdk/bridge/Message;", "origin", "", TypedValues.AttributesType.S_TARGET, "action", "payload", "Lcom/google/gson/JsonElement;", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Long;)Lcom/amazon/geostudio/sdk/bridge/Message;", "response", "error", "Lcom/amazon/geostudio/sdk/bridge/MessageError;", "event", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Message event$default(Companion companion, String str, String str2, String str3, JsonElement jsonElement, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                jsonElement = null;
            }
            return companion.event(str, str2, str3, jsonElement);
        }

        public static /* synthetic */ Message request$default(Companion companion, String str, String str2, String str3, JsonElement jsonElement, Long l2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                jsonElement = null;
            }
            if ((i2 & 16) != 0) {
                l2 = null;
            }
            return companion.request(str, str2, str3, jsonElement, l2);
        }

        public static /* synthetic */ Message response$default(Companion companion, Message message, String str, JsonElement jsonElement, MessageError messageError, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                jsonElement = null;
            }
            if ((i2 & 8) != 0) {
                messageError = null;
            }
            return companion.response(message, str, jsonElement, messageError);
        }

        public final Message event(String origin, String target, String action, JsonElement payload) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Message(null, MessageType.EVENT, origin, target, action, null, null, payload, 0L, 0, null, 1889, null);
        }

        public final Message request(String origin, String target, String action, JsonElement payload, Long timeoutMs) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Message(null, MessageType.REQUEST, origin, target, action, UUID.randomUUID().toString(), null, payload, 0L, 0, timeoutMs, 833, null);
        }

        public final Message response(Message request, String origin, JsonElement payload, MessageError error) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(origin, "origin");
            if (request.getType() == MessageType.REQUEST && request.getCallbackId() == null) {
                throw new IllegalArgumentException("Cannot create a response for a REQUEST without a callbackId");
            }
            return new Message(null, MessageType.RESPONSE, origin, request.getOrigin(), request.getAction(), request.getCallbackId(), error, payload, 0L, 0, null, 1793, null);
        }
    }

    public Message(String id, MessageType type, String origin, String target, String action, String str, MessageError messageError, JsonElement jsonElement, long j2, int i2, Long l2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        this.id = id;
        this.type = type;
        this.origin = origin;
        this.target = target;
        this.action = action;
        this.callbackId = str;
        this.error = messageError;
        this.payload = jsonElement;
        this.timestamp = j2;
        this.version = i2;
        this.timeoutMs = l2;
        if (id == null || type == null || origin == null || target == null || action == null) {
            throw new IllegalArgumentException("Required Message fields must not be null (possible Gson deserialization issue)");
        }
    }

    public /* synthetic */ Message(String str, MessageType messageType, String str2, String str3, String str4, String str5, MessageError messageError, JsonElement jsonElement, long j2, int i2, Long l2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)") : str, messageType, str2, str3, str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : messageError, (i3 & 128) != 0 ? null : jsonElement, (i3 & 256) != 0 ? System.currentTimeMillis() : j2, (i3 & 512) != 0 ? 1 : i2, (i3 & 1024) != 0 ? null : l2);
    }

    public static /* synthetic */ Message copy$default(Message message, String str, MessageType messageType, String str2, String str3, String str4, String str5, MessageError messageError, JsonElement jsonElement, long j2, int i2, Long l2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = message.id;
        }
        if ((i3 & 2) != 0) {
            messageType = message.type;
        }
        if ((i3 & 4) != 0) {
            str2 = message.origin;
        }
        if ((i3 & 8) != 0) {
            str3 = message.target;
        }
        if ((i3 & 16) != 0) {
            str4 = message.action;
        }
        if ((i3 & 32) != 0) {
            str5 = message.callbackId;
        }
        if ((i3 & 64) != 0) {
            messageError = message.error;
        }
        if ((i3 & 128) != 0) {
            jsonElement = message.payload;
        }
        if ((i3 & 256) != 0) {
            j2 = message.timestamp;
        }
        if ((i3 & 512) != 0) {
            i2 = message.version;
        }
        if ((i3 & 1024) != 0) {
            l2 = message.timeoutMs;
        }
        long j3 = j2;
        MessageError messageError2 = messageError;
        JsonElement jsonElement2 = jsonElement;
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        return message.copy(str, messageType, str8, str9, str6, str7, messageError2, jsonElement2, j3, i2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MessageType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCallbackId() {
        return this.callbackId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MessageError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final JsonElement getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final Message copy(String id, MessageType type, String origin, String target, String action, String callbackId, MessageError error, JsonElement payload, long timestamp, int version, Long timeoutMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        return new Message(id, type, origin, target, action, callbackId, error, payload, timestamp, version, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.id, message.id) && this.type == message.type && Intrinsics.areEqual(this.origin, message.origin) && Intrinsics.areEqual(this.target, message.target) && Intrinsics.areEqual(this.action, message.action) && Intrinsics.areEqual(this.callbackId, message.callbackId) && Intrinsics.areEqual(this.error, message.error) && Intrinsics.areEqual(this.payload, message.payload) && this.timestamp == message.timestamp && this.version == message.version && Intrinsics.areEqual(this.timeoutMs, message.timeoutMs);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final MessageError getError() {
        return this.error;
    }

    public final String getId() {
        return this.id;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final JsonElement getPayload() {
        return this.payload;
    }

    public final String getTarget() {
        return this.target;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final MessageType getType() {
        return this.type;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.type.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.origin), 31, this.target), 31, this.action);
        String str = this.callbackId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        MessageError messageError = this.error;
        int iHashCode2 = (iHashCode + (messageError == null ? 0 : messageError.hashCode())) * 31;
        JsonElement jsonElement = this.payload;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.version, F$$ExternalSyntheticOutline1.m((iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31, 31, this.timestamp), 31);
        Long l2 = this.timeoutMs;
        return iM2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        MessageType messageType = this.type;
        String str2 = this.origin;
        String str3 = this.target;
        String str4 = this.action;
        String str5 = this.callbackId;
        MessageError messageError = this.error;
        JsonElement jsonElement = this.payload;
        long j2 = this.timestamp;
        int i2 = this.version;
        Long l2 = this.timeoutMs;
        StringBuilder sb = new StringBuilder("Message(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(messageType);
        sb.append(", origin=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", target=", str3, ", action=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", callbackId=", str5, ", error=");
        sb.append(messageError);
        sb.append(", payload=");
        sb.append(jsonElement);
        sb.append(", timestamp=");
        sb.append(j2);
        sb.append(", version=");
        sb.append(i2);
        sb.append(", timeoutMs=");
        sb.append(l2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
