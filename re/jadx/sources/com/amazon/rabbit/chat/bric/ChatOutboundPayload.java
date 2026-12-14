package com.amazon.rabbit.chat.bric;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.dvic.kmp.dependencies.metrics.MetricEvent;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatOutboundPayload;", "", "messageType", "", "prompt", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "transporterId", "sessionId", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getMessageType", "()Ljava/lang/String;", "getPrompt", "getTransporterType", "getTransporterId", "getSessionId", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChatOutboundPayload {

    @SerializedName("messageType")
    private final String messageType;

    @SerializedName("prompt")
    private final String prompt;

    @SerializedName(MetricEvent.ATTR_SESSION_ID)
    private final String sessionId;

    @SerializedName(KirchhoffDaoConstants.COLUMN_TIMESTAMP)
    private final long timestamp;

    @SerializedName(KirchhoffDaoConstants.COLUMN_TRANSPORTER_ID)
    private final String transporterId;

    @SerializedName("type")
    private final String transporterType;

    public ChatOutboundPayload(String messageType, String prompt, String transporterType, String transporterId, String sessionId, long j2) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.messageType = messageType;
        this.prompt = prompt;
        this.transporterType = transporterType;
        this.transporterId = transporterId;
        this.sessionId = sessionId;
        this.timestamp = j2;
    }

    public /* synthetic */ ChatOutboundPayload(String str, String str2, String str3, String str4, String str5, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "USER" : str, str2, str3, str4, str5, (i2 & 32) != 0 ? System.currentTimeMillis() : j2);
    }

    public static /* synthetic */ ChatOutboundPayload copy$default(ChatOutboundPayload chatOutboundPayload, String str, String str2, String str3, String str4, String str5, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chatOutboundPayload.messageType;
        }
        if ((i2 & 2) != 0) {
            str2 = chatOutboundPayload.prompt;
        }
        if ((i2 & 4) != 0) {
            str3 = chatOutboundPayload.transporterType;
        }
        if ((i2 & 8) != 0) {
            str4 = chatOutboundPayload.transporterId;
        }
        if ((i2 & 16) != 0) {
            str5 = chatOutboundPayload.sessionId;
        }
        if ((i2 & 32) != 0) {
            j2 = chatOutboundPayload.timestamp;
        }
        long j3 = j2;
        String str6 = str5;
        String str7 = str3;
        return chatOutboundPayload.copy(str, str2, str7, str4, str6, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ChatOutboundPayload copy(String messageType, String prompt, String transporterType, String transporterId, String sessionId, long timestamp) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new ChatOutboundPayload(messageType, prompt, transporterType, transporterId, sessionId, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatOutboundPayload)) {
            return false;
        }
        ChatOutboundPayload chatOutboundPayload = (ChatOutboundPayload) other;
        return Intrinsics.areEqual(this.messageType, chatOutboundPayload.messageType) && Intrinsics.areEqual(this.prompt, chatOutboundPayload.prompt) && Intrinsics.areEqual(this.transporterType, chatOutboundPayload.transporterType) && Intrinsics.areEqual(this.transporterId, chatOutboundPayload.transporterId) && Intrinsics.areEqual(this.sessionId, chatOutboundPayload.sessionId) && this.timestamp == chatOutboundPayload.timestamp;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.messageType.hashCode() * 31, 31, this.prompt), 31, this.transporterType), 31, this.transporterId), 31, this.sessionId);
    }

    public String toString() {
        String str = this.messageType;
        String str2 = this.prompt;
        String str3 = this.transporterType;
        String str4 = this.transporterId;
        String str5 = this.sessionId;
        long j2 = this.timestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ChatOutboundPayload(messageType=", str, ", prompt=", str2, ", transporterType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", transporterId=", str4, ", sessionId=");
        Z$$ExternalSyntheticOutline0.m(j2, str5, ", timestamp=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
