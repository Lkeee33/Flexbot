package com.amazon.rabbit.platform.location.integrity;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: SpoofingDetectorConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/SpoofingDetectorConfig;", "", "enabled", "", "freshnessThresholdMs", "", "heartbeatMismatchThresholdMs", "stateDowngradeDebounceMs", "mockingPenaltyMinimumHoldMs", "<init>", "(ZJJJJ)V", "getEnabled", "()Z", "getFreshnessThresholdMs", "()J", "getHeartbeatMismatchThresholdMs", "getStateDowngradeDebounceMs", "getMockingPenaltyMinimumHoldMs", "freshnessCheckIntervalMs", "getFreshnessCheckIntervalMs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "location-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpoofingDetectorConfig {
    public static final int $stable = 0;
    public static final long DEFAULT_FRESHNESS_THRESHOLD_MS = 1200000;
    public static final long DEFAULT_HEARTBEAT_MISMATCH_THRESHOLD_MS = 600000;
    public static final long DEFAULT_PENALTY_MINIMUM_HOLD_MS = 300000;
    public static final long DEFAULT_STATE_DOWNGRADE_DEBOUNCE_MS = 3000;
    public static final long MIN_FRESHNESS_CHECK_INTERVAL_MS = 30000;
    private final boolean enabled;
    private final long freshnessThresholdMs;
    private final long heartbeatMismatchThresholdMs;
    private final long mockingPenaltyMinimumHoldMs;
    private final long stateDowngradeDebounceMs;

    public SpoofingDetectorConfig() {
        this(false, 0L, 0L, 0L, 0L, 31, null);
    }

    public SpoofingDetectorConfig(boolean z2, long j2, long j3, long j4, long j5) {
        this.enabled = z2;
        this.freshnessThresholdMs = j2;
        this.heartbeatMismatchThresholdMs = j3;
        this.stateDowngradeDebounceMs = j4;
        this.mockingPenaltyMinimumHoldMs = j5;
    }

    public /* synthetic */ SpoofingDetectorConfig(boolean z2, long j2, long j3, long j4, long j5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? DEFAULT_FRESHNESS_THRESHOLD_MS : j2, (i2 & 4) != 0 ? 600000L : j3, (i2 & 8) != 0 ? 3000L : j4, (i2 & 16) != 0 ? 300000L : j5);
    }

    public static /* synthetic */ SpoofingDetectorConfig copy$default(SpoofingDetectorConfig spoofingDetectorConfig, boolean z2, long j2, long j3, long j4, long j5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = spoofingDetectorConfig.enabled;
        }
        if ((i2 & 2) != 0) {
            j2 = spoofingDetectorConfig.freshnessThresholdMs;
        }
        if ((i2 & 4) != 0) {
            j3 = spoofingDetectorConfig.heartbeatMismatchThresholdMs;
        }
        if ((i2 & 8) != 0) {
            j4 = spoofingDetectorConfig.stateDowngradeDebounceMs;
        }
        if ((i2 & 16) != 0) {
            j5 = spoofingDetectorConfig.mockingPenaltyMinimumHoldMs;
        }
        long j6 = j5;
        long j7 = j4;
        return spoofingDetectorConfig.copy(z2, j2, j3, j7, j6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFreshnessThresholdMs() {
        return this.freshnessThresholdMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getHeartbeatMismatchThresholdMs() {
        return this.heartbeatMismatchThresholdMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStateDowngradeDebounceMs() {
        return this.stateDowngradeDebounceMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMockingPenaltyMinimumHoldMs() {
        return this.mockingPenaltyMinimumHoldMs;
    }

    public final SpoofingDetectorConfig copy(boolean enabled, long freshnessThresholdMs, long heartbeatMismatchThresholdMs, long stateDowngradeDebounceMs, long mockingPenaltyMinimumHoldMs) {
        return new SpoofingDetectorConfig(enabled, freshnessThresholdMs, heartbeatMismatchThresholdMs, stateDowngradeDebounceMs, mockingPenaltyMinimumHoldMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpoofingDetectorConfig)) {
            return false;
        }
        SpoofingDetectorConfig spoofingDetectorConfig = (SpoofingDetectorConfig) other;
        return this.enabled == spoofingDetectorConfig.enabled && this.freshnessThresholdMs == spoofingDetectorConfig.freshnessThresholdMs && this.heartbeatMismatchThresholdMs == spoofingDetectorConfig.heartbeatMismatchThresholdMs && this.stateDowngradeDebounceMs == spoofingDetectorConfig.stateDowngradeDebounceMs && this.mockingPenaltyMinimumHoldMs == spoofingDetectorConfig.mockingPenaltyMinimumHoldMs;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final long getFreshnessCheckIntervalMs() {
        return RangesKt___RangesKt.coerceAtLeast(this.freshnessThresholdMs / ((long) 10), 30000L);
    }

    public final long getFreshnessThresholdMs() {
        return this.freshnessThresholdMs;
    }

    public final long getHeartbeatMismatchThresholdMs() {
        return this.heartbeatMismatchThresholdMs;
    }

    public final long getMockingPenaltyMinimumHoldMs() {
        return this.mockingPenaltyMinimumHoldMs;
    }

    public final long getStateDowngradeDebounceMs() {
        return this.stateDowngradeDebounceMs;
    }

    public int hashCode() {
        return Long.hashCode(this.mockingPenaltyMinimumHoldMs) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(Boolean.hashCode(this.enabled) * 31, 31, this.freshnessThresholdMs), 31, this.heartbeatMismatchThresholdMs), 31, this.stateDowngradeDebounceMs);
    }

    public String toString() {
        boolean z2 = this.enabled;
        long j2 = this.freshnessThresholdMs;
        long j3 = this.heartbeatMismatchThresholdMs;
        long j4 = this.stateDowngradeDebounceMs;
        long j5 = this.mockingPenaltyMinimumHoldMs;
        StringBuilder sb = new StringBuilder("SpoofingDetectorConfig(enabled=");
        sb.append(z2);
        sb.append(", freshnessThresholdMs=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", heartbeatMismatchThresholdMs=", ", stateDowngradeDebounceMs=", sb);
        sb.append(j4);
        return F$$ExternalSyntheticOutline2.m(j5, ", mockingPenaltyMinimumHoldMs=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
