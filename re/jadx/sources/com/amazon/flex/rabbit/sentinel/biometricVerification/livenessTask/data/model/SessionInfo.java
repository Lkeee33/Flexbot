package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionInfo.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/SessionInfo;", "", "sessionId", "", "validationId", "credentials", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Credentials;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Credentials;)V", "getSessionId", "()Ljava/lang/String;", "getValidationId", "getCredentials", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Credentials;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionInfo {
    public static final int $stable = 0;
    private final Credentials credentials;
    private final String sessionId;
    private final String validationId;

    public SessionInfo(String sessionId, String validationId, Credentials credentials) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(validationId, "validationId");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        this.sessionId = sessionId;
        this.validationId = validationId;
        this.credentials = credentials;
    }

    public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, String str, String str2, Credentials credentials, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sessionInfo.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = sessionInfo.validationId;
        }
        if ((i2 & 4) != 0) {
            credentials = sessionInfo.credentials;
        }
        return sessionInfo.copy(str, str2, credentials);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValidationId() {
        return this.validationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Credentials getCredentials() {
        return this.credentials;
    }

    public final SessionInfo copy(String sessionId, String validationId, Credentials credentials) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(validationId, "validationId");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        return new SessionInfo(sessionId, validationId, credentials);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionInfo)) {
            return false;
        }
        SessionInfo sessionInfo = (SessionInfo) other;
        return Intrinsics.areEqual(this.sessionId, sessionInfo.sessionId) && Intrinsics.areEqual(this.validationId, sessionInfo.validationId) && Intrinsics.areEqual(this.credentials, sessionInfo.credentials);
    }

    public final Credentials getCredentials() {
        return this.credentials;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getValidationId() {
        return this.validationId;
    }

    public int hashCode() {
        return this.credentials.hashCode() + c$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.validationId);
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.validationId;
        Credentials credentials = this.credentials;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SessionInfo(sessionId=", str, ", validationId=", str2, ", credentials=");
        sbM.append(credentials);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
