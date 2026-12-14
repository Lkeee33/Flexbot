package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetProviderDetailsDocumentRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentRequest;", "", "messageMetadata", "Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "sessionId", "", "version", "(Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;Ljava/lang/String;Ljava/lang/String;)V", "getMessageMetadata", "()Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "getSessionId", "()Ljava/lang/String;", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GetProviderDetailsDocumentRequest {
    private final MessageMetadata messageMetadata;
    private final String sessionId;
    private final String version;

    public GetProviderDetailsDocumentRequest(MessageMetadata messageMetadata, String str) {
        this(messageMetadata, str, null, 4, null);
    }

    public GetProviderDetailsDocumentRequest(MessageMetadata messageMetadata, String sessionId, String str) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        this.messageMetadata = messageMetadata;
        this.sessionId = sessionId;
        this.version = str;
    }

    public /* synthetic */ GetProviderDetailsDocumentRequest(MessageMetadata messageMetadata, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageMetadata, str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ GetProviderDetailsDocumentRequest copy$default(GetProviderDetailsDocumentRequest getProviderDetailsDocumentRequest, MessageMetadata messageMetadata, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageMetadata = getProviderDetailsDocumentRequest.messageMetadata;
        }
        if ((i2 & 2) != 0) {
            str = getProviderDetailsDocumentRequest.sessionId;
        }
        if ((i2 & 4) != 0) {
            str2 = getProviderDetailsDocumentRequest.version;
        }
        return getProviderDetailsDocumentRequest.copy(messageMetadata, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final GetProviderDetailsDocumentRequest copy(MessageMetadata messageMetadata, String sessionId, String version) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        return new GetProviderDetailsDocumentRequest(messageMetadata, sessionId, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderDetailsDocumentRequest)) {
            return false;
        }
        GetProviderDetailsDocumentRequest getProviderDetailsDocumentRequest = (GetProviderDetailsDocumentRequest) other;
        return Intrinsics.areEqual(this.messageMetadata, getProviderDetailsDocumentRequest.messageMetadata) && Intrinsics.areEqual(this.sessionId, getProviderDetailsDocumentRequest.sessionId) && Intrinsics.areEqual(this.version, getProviderDetailsDocumentRequest.version);
    }

    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        MessageMetadata messageMetadata = this.messageMetadata;
        int iHashCode = (messageMetadata != null ? messageMetadata.hashCode() : 0) * 31;
        String str = this.sessionId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.version;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetProviderDetailsDocumentRequest(messageMetadata=");
        sb.append(this.messageMetadata);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", version=");
        return G$$ExternalSyntheticOutline0.m(sb, this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
