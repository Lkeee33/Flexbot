package com.amazon.rabbit.olsen;

import a.F$$ExternalSyntheticOutline1;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionConfig.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/olsen/ConnectionConfig;", "", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "", "queryTimeoutMs", "", "connectTimeoutMs", "idleTimeoutMs", "maxRetries", "", "<init>", "(Ljava/lang/String;JJJI)V", "getEndpoint", "()Ljava/lang/String;", "getQueryTimeoutMs", "()J", "getConnectTimeoutMs", "getIdleTimeoutMs", "getMaxRetries", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectionConfig {
    private final long connectTimeoutMs;
    private final String endpoint;
    private final long idleTimeoutMs;
    private final int maxRetries;
    private final long queryTimeoutMs;

    public ConnectionConfig() {
        this(null, 0L, 0L, 0L, 0, 31, null);
    }

    public ConnectionConfig(String str, long j2, long j3, long j4, int i2) {
        this.endpoint = str;
        this.queryTimeoutMs = j2;
        this.connectTimeoutMs = j3;
        this.idleTimeoutMs = j4;
        this.maxRetries = i2;
    }

    public /* synthetic */ ConnectionConfig(String str, long j2, long j3, long j4, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 30000L : j2, (i3 & 4) != 0 ? 10000L : j3, (i3 & 8) != 0 ? 600000L : j4, (i3 & 16) != 0 ? 3 : i2);
    }

    public static /* synthetic */ ConnectionConfig copy$default(ConnectionConfig connectionConfig, String str, long j2, long j3, long j4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = connectionConfig.endpoint;
        }
        if ((i3 & 2) != 0) {
            j2 = connectionConfig.queryTimeoutMs;
        }
        if ((i3 & 4) != 0) {
            j3 = connectionConfig.connectTimeoutMs;
        }
        if ((i3 & 8) != 0) {
            j4 = connectionConfig.idleTimeoutMs;
        }
        if ((i3 & 16) != 0) {
            i2 = connectionConfig.maxRetries;
        }
        int i4 = i2;
        long j5 = j4;
        return connectionConfig.copy(str, j2, j3, j5, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getQueryTimeoutMs() {
        return this.queryTimeoutMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getIdleTimeoutMs() {
        return this.idleTimeoutMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final ConnectionConfig copy(String endpoint, long queryTimeoutMs, long connectTimeoutMs, long idleTimeoutMs, int maxRetries) {
        return new ConnectionConfig(endpoint, queryTimeoutMs, connectTimeoutMs, idleTimeoutMs, maxRetries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionConfig)) {
            return false;
        }
        ConnectionConfig connectionConfig = (ConnectionConfig) other;
        return Intrinsics.areEqual(this.endpoint, connectionConfig.endpoint) && this.queryTimeoutMs == connectionConfig.queryTimeoutMs && this.connectTimeoutMs == connectionConfig.connectTimeoutMs && this.idleTimeoutMs == connectionConfig.idleTimeoutMs && this.maxRetries == connectionConfig.maxRetries;
    }

    public final long getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final long getIdleTimeoutMs() {
        return this.idleTimeoutMs;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final long getQueryTimeoutMs() {
        return this.queryTimeoutMs;
    }

    public int hashCode() {
        String str = this.endpoint;
        return Integer.hashCode(this.maxRetries) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m((str == null ? 0 : str.hashCode()) * 31, 31, this.queryTimeoutMs), 31, this.connectTimeoutMs), 31, this.idleTimeoutMs);
    }

    public String toString() {
        String str = this.endpoint;
        long j2 = this.queryTimeoutMs;
        long j3 = this.connectTimeoutMs;
        long j4 = this.idleTimeoutMs;
        int i2 = this.maxRetries;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "ConnectionConfig(endpoint=", str, ", queryTimeoutMs=");
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", connectTimeoutMs=", ", idleTimeoutMs=", sbM);
        sbM.append(j4);
        sbM.append(", maxRetries=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
