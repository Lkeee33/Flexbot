package com.amazon.nebulasdk.core.services.model;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.HeaderName;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionResponse.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/core/services/model/SessionResponse;", "", "sessionId", "", HeaderName.NONCE_PARAM, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getNonce", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionResponse {
    private final String nonce;
    private final String sessionId;

    public SessionResponse(String sessionId, String nonce) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        this.sessionId = sessionId;
        this.nonce = nonce;
    }

    public static /* synthetic */ SessionResponse copy$default(SessionResponse sessionResponse, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sessionResponse.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = sessionResponse.nonce;
        }
        return sessionResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    public final SessionResponse copy(String sessionId, String nonce) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        return new SessionResponse(sessionId, nonce);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionResponse)) {
            return false;
        }
        SessionResponse sessionResponse = (SessionResponse) other;
        return Intrinsics.areEqual(this.sessionId, sessionResponse.sessionId) && Intrinsics.areEqual(this.nonce, sessionResponse.nonce);
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.nonce.hashCode() + (this.sessionId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("SessionResponse(sessionId=", this.sessionId, ", nonce=", this.nonce, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
