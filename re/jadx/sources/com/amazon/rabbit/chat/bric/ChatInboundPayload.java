package com.amazon.rabbit.chat.bric;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatInboundPayload;", "", "agentResponse", "", "correlationId", "sessionId", "conversationId", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getAgentResponse", "()Ljava/lang/String;", "getCorrelationId", "getSessionId", "getConversationId", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/amazon/rabbit/chat/bric/ChatInboundPayload;", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChatInboundPayload {

    @SerializedName("agentResponse")
    private final String agentResponse;

    @SerializedName("conversationId")
    private final String conversationId;

    @SerializedName("correlationId")
    private final String correlationId;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName(KirchhoffDaoConstants.COLUMN_TIMESTAMP)
    private final Long timestamp;

    public ChatInboundPayload(String str, String str2, String str3, String str4, Long l2) {
        this.agentResponse = str;
        this.correlationId = str2;
        this.sessionId = str3;
        this.conversationId = str4;
        this.timestamp = l2;
    }

    public static /* synthetic */ ChatInboundPayload copy$default(ChatInboundPayload chatInboundPayload, String str, String str2, String str3, String str4, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chatInboundPayload.agentResponse;
        }
        if ((i2 & 2) != 0) {
            str2 = chatInboundPayload.correlationId;
        }
        if ((i2 & 4) != 0) {
            str3 = chatInboundPayload.sessionId;
        }
        if ((i2 & 8) != 0) {
            str4 = chatInboundPayload.conversationId;
        }
        if ((i2 & 16) != 0) {
            l2 = chatInboundPayload.timestamp;
        }
        Long l3 = l2;
        String str5 = str3;
        return chatInboundPayload.copy(str, str2, str5, str4, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentResponse() {
        return this.agentResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final ChatInboundPayload copy(String agentResponse, String correlationId, String sessionId, String conversationId, Long timestamp) {
        return new ChatInboundPayload(agentResponse, correlationId, sessionId, conversationId, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatInboundPayload)) {
            return false;
        }
        ChatInboundPayload chatInboundPayload = (ChatInboundPayload) other;
        return Intrinsics.areEqual(this.agentResponse, chatInboundPayload.agentResponse) && Intrinsics.areEqual(this.correlationId, chatInboundPayload.correlationId) && Intrinsics.areEqual(this.sessionId, chatInboundPayload.sessionId) && Intrinsics.areEqual(this.conversationId, chatInboundPayload.conversationId) && Intrinsics.areEqual(this.timestamp, chatInboundPayload.timestamp);
    }

    public final String getAgentResponse() {
        return this.agentResponse;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getCorrelationId() {
        return this.correlationId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.agentResponse;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.correlationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.conversationId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.timestamp;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        String str = this.agentResponse;
        String str2 = this.correlationId;
        String str3 = this.sessionId;
        String str4 = this.conversationId;
        Long l2 = this.timestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ChatInboundPayload(agentResponse=", str, ", correlationId=", str2, ", sessionId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", conversationId=", str4, ", timestamp=");
        return j$a$$ExternalSyntheticOutline0.m(sbM, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
