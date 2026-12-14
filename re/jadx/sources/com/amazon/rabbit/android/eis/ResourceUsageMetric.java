package com.amazon.rabbit.android.eis;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceUsageMetric.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/eis/ResourceUsageMetric;", "", "windowDurationMs", "", "battery", "Lcom/amazon/rabbit/android/eis/BatteryMetric;", "network", "Lcom/amazon/rabbit/android/eis/NetworkMetric;", "<init>", "(JLcom/amazon/rabbit/android/eis/BatteryMetric;Lcom/amazon/rabbit/android/eis/NetworkMetric;)V", "getWindowDurationMs", "()J", "getBattery", "()Lcom/amazon/rabbit/android/eis/BatteryMetric;", "getNetwork", "()Lcom/amazon/rabbit/android/eis/NetworkMetric;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResourceUsageMetric {
    public static final int $stable = 0;
    private final BatteryMetric battery;
    private final NetworkMetric network;
    private final long windowDurationMs;

    public ResourceUsageMetric(long j2, BatteryMetric batteryMetric, NetworkMetric networkMetric) {
        this.windowDurationMs = j2;
        this.battery = batteryMetric;
        this.network = networkMetric;
    }

    public static /* synthetic */ ResourceUsageMetric copy$default(ResourceUsageMetric resourceUsageMetric, long j2, BatteryMetric batteryMetric, NetworkMetric networkMetric, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = resourceUsageMetric.windowDurationMs;
        }
        if ((i2 & 2) != 0) {
            batteryMetric = resourceUsageMetric.battery;
        }
        if ((i2 & 4) != 0) {
            networkMetric = resourceUsageMetric.network;
        }
        return resourceUsageMetric.copy(j2, batteryMetric, networkMetric);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWindowDurationMs() {
        return this.windowDurationMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BatteryMetric getBattery() {
        return this.battery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NetworkMetric getNetwork() {
        return this.network;
    }

    public final ResourceUsageMetric copy(long windowDurationMs, BatteryMetric battery, NetworkMetric network) {
        return new ResourceUsageMetric(windowDurationMs, battery, network);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceUsageMetric)) {
            return false;
        }
        ResourceUsageMetric resourceUsageMetric = (ResourceUsageMetric) other;
        return this.windowDurationMs == resourceUsageMetric.windowDurationMs && Intrinsics.areEqual(this.battery, resourceUsageMetric.battery) && Intrinsics.areEqual(this.network, resourceUsageMetric.network);
    }

    public final BatteryMetric getBattery() {
        return this.battery;
    }

    public final NetworkMetric getNetwork() {
        return this.network;
    }

    public final long getWindowDurationMs() {
        return this.windowDurationMs;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.windowDurationMs) * 31;
        BatteryMetric batteryMetric = this.battery;
        int iHashCode2 = (iHashCode + (batteryMetric == null ? 0 : batteryMetric.hashCode())) * 31;
        NetworkMetric networkMetric = this.network;
        return iHashCode2 + (networkMetric != null ? networkMetric.hashCode() : 0);
    }

    public String toString() {
        return "ResourceUsageMetric(windowDurationMs=" + this.windowDurationMs + ", battery=" + this.battery + ", network=" + this.network + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
