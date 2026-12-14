package com.amazon.rabbit.android.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.quality.MemoryMetrics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryStatsAggregator.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\t\u0010\b\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/metrics/MemoryLegacyStat;", "Lcom/amazon/rabbit/android/metrics/Stat;", "memoryMetrics", "Lcom/amazon/android/quality/MemoryMetrics;", "<init>", "(Lcom/amazon/android/quality/MemoryMetrics;)V", "isValid", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MemoryLegacyStat implements Stat {
    public static final int $stable = 8;
    private final MemoryMetrics memoryMetrics;

    public MemoryLegacyStat(MemoryMetrics memoryMetrics) {
        Intrinsics.checkNotNullParameter(memoryMetrics, "memoryMetrics");
        this.memoryMetrics = memoryMetrics;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final MemoryMetrics getMemoryMetrics() {
        return this.memoryMetrics;
    }

    public static /* synthetic */ MemoryLegacyStat copy$default(MemoryLegacyStat memoryLegacyStat, MemoryMetrics memoryMetrics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            memoryMetrics = memoryLegacyStat.memoryMetrics;
        }
        return memoryLegacyStat.copy(memoryMetrics);
    }

    public final MemoryLegacyStat copy(MemoryMetrics memoryMetrics) {
        Intrinsics.checkNotNullParameter(memoryMetrics, "memoryMetrics");
        return new MemoryLegacyStat(memoryMetrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MemoryLegacyStat) && Intrinsics.areEqual(this.memoryMetrics, ((MemoryLegacyStat) other).memoryMetrics);
    }

    public int hashCode() {
        return this.memoryMetrics.hashCode();
    }

    @Override // com.amazon.rabbit.android.metrics.Stat
    public boolean isValid() {
        return this.memoryMetrics.getTotalAppPss() > 0;
    }

    public String toString() {
        return "MemoryLegacyStat(memoryMetrics=" + this.memoryMetrics + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
