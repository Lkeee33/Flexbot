package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetProviderDetailsDocumentRequestV2.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentRequestV2;", "", "sessionId", "", "version", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class GetProviderDetailsDocumentRequestV2 {
    private final String sessionId;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public GetProviderDetailsDocumentRequestV2(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public GetProviderDetailsDocumentRequestV2(String sessionId, String str) {
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        this.sessionId = sessionId;
        this.version = str;
    }

    public /* synthetic */ GetProviderDetailsDocumentRequestV2(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ GetProviderDetailsDocumentRequestV2 copy$default(GetProviderDetailsDocumentRequestV2 getProviderDetailsDocumentRequestV2, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getProviderDetailsDocumentRequestV2.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = getProviderDetailsDocumentRequestV2.version;
        }
        return getProviderDetailsDocumentRequestV2.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final GetProviderDetailsDocumentRequestV2 copy(String sessionId, String version) {
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        return new GetProviderDetailsDocumentRequestV2(sessionId, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderDetailsDocumentRequestV2)) {
            return false;
        }
        GetProviderDetailsDocumentRequestV2 getProviderDetailsDocumentRequestV2 = (GetProviderDetailsDocumentRequestV2) other;
        return Intrinsics.areEqual(this.sessionId, getProviderDetailsDocumentRequestV2.sessionId) && Intrinsics.areEqual(this.version, getProviderDetailsDocumentRequestV2.version);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.version;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetProviderDetailsDocumentRequestV2(sessionId=");
        sb.append(this.sessionId);
        sb.append(", version=");
        return G$$ExternalSyntheticOutline0.m(sb, this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
