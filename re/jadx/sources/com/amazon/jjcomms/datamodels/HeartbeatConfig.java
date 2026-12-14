package com.amazon.jjcomms.datamodels;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Configs.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/jjcomms/datamodels/HeartbeatConfig;", "", "inactivityTimeout", "", "heartbeatInterval", "maxFailedHeartbeats", "", "<init>", "(JJI)V", "getInactivityTimeout", "()J", "getHeartbeatInterval", "getMaxFailedHeartbeats", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HeartbeatConfig {
    private final long heartbeatInterval;
    private final long inactivityTimeout;
    private final int maxFailedHeartbeats;

    public HeartbeatConfig(long j2, long j3, int i2) {
        this.inactivityTimeout = j2;
        this.heartbeatInterval = j3;
        this.maxFailedHeartbeats = i2;
    }

    public static /* synthetic */ HeartbeatConfig copy$default(HeartbeatConfig heartbeatConfig, long j2, long j3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j2 = heartbeatConfig.inactivityTimeout;
        }
        long j4 = j2;
        if ((i3 & 2) != 0) {
            j3 = heartbeatConfig.heartbeatInterval;
        }
        long j5 = j3;
        if ((i3 & 4) != 0) {
            i2 = heartbeatConfig.maxFailedHeartbeats;
        }
        return heartbeatConfig.copy(j4, j5, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInactivityTimeout() {
        return this.inactivityTimeout;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getHeartbeatInterval() {
        return this.heartbeatInterval;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxFailedHeartbeats() {
        return this.maxFailedHeartbeats;
    }

    public final HeartbeatConfig copy(long inactivityTimeout, long heartbeatInterval, int maxFailedHeartbeats) {
        return new HeartbeatConfig(inactivityTimeout, heartbeatInterval, maxFailedHeartbeats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeartbeatConfig)) {
            return false;
        }
        HeartbeatConfig heartbeatConfig = (HeartbeatConfig) other;
        return this.inactivityTimeout == heartbeatConfig.inactivityTimeout && this.heartbeatInterval == heartbeatConfig.heartbeatInterval && this.maxFailedHeartbeats == heartbeatConfig.maxFailedHeartbeats;
    }

    public final long getHeartbeatInterval() {
        return this.heartbeatInterval;
    }

    public final long getInactivityTimeout() {
        return this.inactivityTimeout;
    }

    public final int getMaxFailedHeartbeats() {
        return this.maxFailedHeartbeats;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxFailedHeartbeats) + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.inactivityTimeout) * 31, 31, this.heartbeatInterval);
    }

    public String toString() {
        long j2 = this.inactivityTimeout;
        long j3 = this.heartbeatInterval;
        int i2 = this.maxFailedHeartbeats;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "HeartbeatConfig(inactivityTimeout=", ", heartbeatInterval=");
        sbM.append(j3);
        sbM.append(", maxFailedHeartbeats=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
