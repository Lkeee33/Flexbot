package com.bugsnag.android.performance.internal.metrics;

import androidx.annotation.RestrictTo;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CpuMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CpuMetricsSnapshot extends LinkedMetricsSnapshot<CpuMetricsSnapshot> {
    public final int bufferIndex;

    public CpuMetricsSnapshot(int i2) {
        this.bufferIndex = i2;
    }

    public static CpuMetricsSnapshot copy$default(CpuMetricsSnapshot cpuMetricsSnapshot, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = cpuMetricsSnapshot.bufferIndex;
        }
        cpuMetricsSnapshot.getClass();
        return new CpuMetricsSnapshot(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CpuMetricsSnapshot) && this.bufferIndex == ((CpuMetricsSnapshot) obj).bufferIndex;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bufferIndex);
    }

    public final String toString() {
        return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("CpuMetricsSnapshot(bufferIndex="), this.bufferIndex, ')');
    }
}
