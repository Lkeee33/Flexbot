package com.amazon.rabbitjj.jackjack;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JJDriverSessionController.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/JJSessionInfo;", "", "sessionId", "", "dsn", "macAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getDsn", "getMacAddress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JJSessionInfo {
    public static final int $stable = 0;
    private final String dsn;
    private final String macAddress;
    private final String sessionId;

    public JJSessionInfo(String sessionId, String dsn, String macAddress) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(dsn, "dsn");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.sessionId = sessionId;
        this.dsn = dsn;
        this.macAddress = macAddress;
    }

    public static /* synthetic */ JJSessionInfo copy$default(JJSessionInfo jJSessionInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = jJSessionInfo.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = jJSessionInfo.dsn;
        }
        if ((i2 & 4) != 0) {
            str3 = jJSessionInfo.macAddress;
        }
        return jJSessionInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDsn() {
        return this.dsn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    public final JJSessionInfo copy(String sessionId, String dsn, String macAddress) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(dsn, "dsn");
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        return new JJSessionInfo(sessionId, dsn, macAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JJSessionInfo)) {
            return false;
        }
        JJSessionInfo jJSessionInfo = (JJSessionInfo) other;
        return Intrinsics.areEqual(this.sessionId, jJSessionInfo.sessionId) && Intrinsics.areEqual(this.dsn, jJSessionInfo.dsn) && Intrinsics.areEqual(this.macAddress, jJSessionInfo.macAddress);
    }

    public final String getDsn() {
        return this.dsn;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.macAddress.hashCode() + c$$ExternalSyntheticOutline0.m(this.sessionId.hashCode() * 31, 31, this.dsn);
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.dsn;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("JJSessionInfo(sessionId=", str, ", dsn=", str2, ", macAddress="), this.macAddress, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
