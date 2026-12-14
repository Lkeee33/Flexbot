package com.withpersona.sdk2.inquiry.device;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceMetricsCollector.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DeviceMetrics {
    public final Long availableStorageBytes;
    public final PhoneCallStatus phoneCallStatus;
    public final Long timeSinceBootMs;
    public final Long totalMemoryBytes;

    public DeviceMetrics(Long l2, Long l3, Long l4, PhoneCallStatus phoneCallStatus) {
        this.timeSinceBootMs = l2;
        this.totalMemoryBytes = l3;
        this.availableStorageBytes = l4;
        this.phoneCallStatus = phoneCallStatus;
    }

    public static DeviceMetrics copy$default(DeviceMetrics deviceMetrics, Long l2, Long l3, Long l4, PhoneCallStatus phoneCallStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = deviceMetrics.timeSinceBootMs;
        }
        if ((i2 & 2) != 0) {
            l3 = deviceMetrics.totalMemoryBytes;
        }
        if ((i2 & 4) != 0) {
            l4 = deviceMetrics.availableStorageBytes;
        }
        if ((i2 & 8) != 0) {
            phoneCallStatus = deviceMetrics.phoneCallStatus;
        }
        deviceMetrics.getClass();
        return new DeviceMetrics(l2, l3, l4, phoneCallStatus);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceMetrics)) {
            return false;
        }
        DeviceMetrics deviceMetrics = (DeviceMetrics) obj;
        return Intrinsics.areEqual(this.timeSinceBootMs, deviceMetrics.timeSinceBootMs) && Intrinsics.areEqual(this.totalMemoryBytes, deviceMetrics.totalMemoryBytes) && Intrinsics.areEqual(this.availableStorageBytes, deviceMetrics.availableStorageBytes) && this.phoneCallStatus == deviceMetrics.phoneCallStatus;
    }

    public final int hashCode() {
        Long l2 = this.timeSinceBootMs;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.totalMemoryBytes;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.availableStorageBytes;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        PhoneCallStatus phoneCallStatus = this.phoneCallStatus;
        return iHashCode3 + (phoneCallStatus != null ? phoneCallStatus.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceMetrics(timeSinceBootMs=" + this.timeSinceBootMs + ", totalMemoryBytes=" + this.totalMemoryBytes + ", availableStorageBytes=" + this.availableStorageBytes + ", phoneCallStatus=" + this.phoneCallStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
