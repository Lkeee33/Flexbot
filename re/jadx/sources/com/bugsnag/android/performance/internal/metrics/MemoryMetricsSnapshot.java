package com.bugsnag.android.performance.internal.metrics;

import androidx.annotation.RestrictTo;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: MemoryMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class MemoryMetricsSnapshot extends LinkedMetricsSnapshot<MemoryMetricsSnapshot> {
    public final int bufferIndex;

    public MemoryMetricsSnapshot(int i2) {
        this.bufferIndex = i2;
    }

    public static MemoryMetricsSnapshot copy$default(MemoryMetricsSnapshot memoryMetricsSnapshot, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = memoryMetricsSnapshot.bufferIndex;
        }
        memoryMetricsSnapshot.getClass();
        return new MemoryMetricsSnapshot(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemoryMetricsSnapshot) && this.bufferIndex == ((MemoryMetricsSnapshot) obj).bufferIndex;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bufferIndex);
    }

    public final String toString() {
        return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("MemoryMetricsSnapshot(bufferIndex="), this.bufferIndex, ')');
    }
}
