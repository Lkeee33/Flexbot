package com.amazon.location.interfaces.mock;

import a.F$$ExternalSyntheticOutline0;
import android.os.SystemClock;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GnssSystemStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/location/interfaces/mock/GnssSystemStatus;", "", "timeSinceDeviceBootMs", "", "satelliteCount", "", "satelliteCountUsedInFix", "<init>", "(JII)V", "getTimeSinceDeviceBootMs", "()J", "getSatelliteCount", "()I", "getSatelliteCountUsedInFix", "isActive", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GnssSystemStatus {
    private static final long GNSS_STALENESS_THRESHOLD = 60000;
    private final int satelliteCount;
    private final int satelliteCountUsedInFix;
    private final long timeSinceDeviceBootMs;

    public GnssSystemStatus(long j2, int i2, int i3) {
        this.timeSinceDeviceBootMs = j2;
        this.satelliteCount = i2;
        this.satelliteCountUsedInFix = i3;
    }

    public /* synthetic */ GnssSystemStatus(long j2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, i2, (i4 & 4) != 0 ? -1 : i3);
    }

    public static /* synthetic */ GnssSystemStatus copy$default(GnssSystemStatus gnssSystemStatus, long j2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j2 = gnssSystemStatus.timeSinceDeviceBootMs;
        }
        if ((i4 & 2) != 0) {
            i2 = gnssSystemStatus.satelliteCount;
        }
        if ((i4 & 4) != 0) {
            i3 = gnssSystemStatus.satelliteCountUsedInFix;
        }
        return gnssSystemStatus.copy(j2, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimeSinceDeviceBootMs() {
        return this.timeSinceDeviceBootMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSatelliteCount() {
        return this.satelliteCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSatelliteCountUsedInFix() {
        return this.satelliteCountUsedInFix;
    }

    public final GnssSystemStatus copy(long timeSinceDeviceBootMs, int satelliteCount, int satelliteCountUsedInFix) {
        return new GnssSystemStatus(timeSinceDeviceBootMs, satelliteCount, satelliteCountUsedInFix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GnssSystemStatus)) {
            return false;
        }
        GnssSystemStatus gnssSystemStatus = (GnssSystemStatus) other;
        return this.timeSinceDeviceBootMs == gnssSystemStatus.timeSinceDeviceBootMs && this.satelliteCount == gnssSystemStatus.satelliteCount && this.satelliteCountUsedInFix == gnssSystemStatus.satelliteCountUsedInFix;
    }

    public final int getSatelliteCount() {
        return this.satelliteCount;
    }

    public final int getSatelliteCountUsedInFix() {
        return this.satelliteCountUsedInFix;
    }

    public final long getTimeSinceDeviceBootMs() {
        return this.timeSinceDeviceBootMs;
    }

    public int hashCode() {
        return Integer.hashCode(this.satelliteCountUsedInFix) + F$$ExternalSyntheticOutline0.m(this.satelliteCount, Long.hashCode(this.timeSinceDeviceBootMs) * 31, 31);
    }

    public final boolean isActive() {
        return SystemClock.elapsedRealtime() - this.timeSinceDeviceBootMs < 60000;
    }

    public String toString() {
        long j2 = this.timeSinceDeviceBootMs;
        int i2 = this.satelliteCount;
        int i3 = this.satelliteCountUsedInFix;
        StringBuilder sb = new StringBuilder("GnssSystemStatus(timeSinceDeviceBootMs=");
        sb.append(j2);
        sb.append(", satelliteCount=");
        sb.append(i2);
        return AesGcmProtoSerialization$$ExternalSyntheticLambda2.m(sb, ", satelliteCountUsedInFix=", i3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
