package com.amazon.android.quality;

import android.app.ActivityManager;
import android.os.Debug;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.keys.EventMetrics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: MemoryStats.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/android/quality/MemoryStats;", "Lcom/amazon/android/quality/QualityStats;", "Lcom/amazon/android/quality/MemoryMetrics;", "activityManager", "Landroid/app/ActivityManager;", "<init>", "(Landroid/app/ActivityManager;)V", "avgMemoryMetrics", "curMemoryMetrics", "totalMemoryMetrics", "maxMemoryMetrics", EventMetrics.COUNTER, "", "memoryInfo", "Landroid/os/Debug$MemoryInfo;", "activityMemoryInfo", "Landroid/app/ActivityManager$MemoryInfo;", "getMemoryStat", "name", "", "collectStatSample", "", "getQualityMetric", "getAvgQualityMetric", "getMaxQualityMetric", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MemoryStats implements QualityStats<MemoryMetrics> {
    private final ActivityManager activityManager;
    private final ActivityManager.MemoryInfo activityMemoryInfo;
    private MemoryMetrics avgMemoryMetrics;
    private long counter;
    private MemoryMetrics curMemoryMetrics;
    private MemoryMetrics maxMemoryMetrics;
    private final Debug.MemoryInfo memoryInfo;
    private MemoryMetrics totalMemoryMetrics;

    @Inject
    public MemoryStats(ActivityManager activityManager) {
        Intrinsics.checkNotNullParameter(activityManager, "activityManager");
        this.activityManager = activityManager;
        this.totalMemoryMetrics = new MemoryMetrics(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
        this.maxMemoryMetrics = new MemoryMetrics(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L);
        this.memoryInfo = new Debug.MemoryInfo();
        this.activityMemoryInfo = new ActivityManager.MemoryInfo();
    }

    private final long getMemoryStat(String name) {
        Long longOrNull;
        String memoryStat = this.memoryInfo.getMemoryStat(name);
        if (memoryStat == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(memoryStat)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    @Override // com.amazon.android.quality.QualityStats
    public void collectStatSample() {
        MemoryMetrics memoryMetrics;
        Debug.getMemoryInfo(this.memoryInfo);
        this.activityManager.getMemoryInfo(this.activityMemoryInfo);
        synchronized (this) {
            try {
                ActivityManager.MemoryInfo memoryInfo = this.activityMemoryInfo;
                MemoryMetrics memoryMetrics2 = new MemoryMetrics(memoryInfo.totalMem >> 20, memoryInfo.availMem >> 20, Runtime.getRuntime().maxMemory() >> 20, Runtime.getRuntime().totalMemory() >> 20, Runtime.getRuntime().freeMemory() >> 20, Debug.getNativeHeapSize() >> 20, Debug.getNativeHeapFreeSize() >> 20, Debug.getNativeHeapAllocatedSize() >> 20, getMemoryStat("summary.native-heap") >> 10, getMemoryStat("summary.java-heap") >> 10, getMemoryStat("summary.total-pss") >> 10, getMemoryStat("summary.code") >> 10, getMemoryStat("summary.system") >> 10);
                this.curMemoryMetrics = memoryMetrics2;
                this.counter++;
                MemoryMetrics memoryMetricsSum = this.totalMemoryMetrics.sum(memoryMetrics2);
                this.totalMemoryMetrics = memoryMetricsSum;
                if (this.counter == 0) {
                    memoryMetrics = this.curMemoryMetrics;
                    if (memoryMetrics == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("curMemoryMetrics");
                        memoryMetrics = null;
                    }
                } else {
                    memoryMetrics = new MemoryMetrics(memoryMetricsSum.getTotalDeviceMem(), this.totalMemoryMetrics.getFreeDeviceMem() / this.counter, this.totalMemoryMetrics.getMaxJVMMem(), this.totalMemoryMetrics.getTotalJVMMem() / this.counter, this.totalMemoryMetrics.getFreeJVMMem() / this.counter, this.totalMemoryMetrics.getTotalNativeHeap() / this.counter, this.totalMemoryMetrics.getFreeNativeHeap() / this.counter, this.totalMemoryMetrics.getAllocatedNativeHeap() / this.counter, this.totalMemoryMetrics.getNativeHeapPss() / this.counter, this.totalMemoryMetrics.getJavaHeapUsage() / this.counter, this.totalMemoryMetrics.getTotalAppPss() / this.counter, this.totalMemoryMetrics.getCodeUsage() / this.counter, this.totalMemoryMetrics.getSystemUsage() / this.counter);
                }
                this.avgMemoryMetrics = memoryMetrics;
                MemoryMetrics memoryMetrics3 = this.maxMemoryMetrics;
                MemoryMetrics memoryMetrics4 = this.curMemoryMetrics;
                if (memoryMetrics4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curMemoryMetrics");
                    memoryMetrics4 = null;
                }
                this.maxMemoryMetrics = memoryMetrics3.max(memoryMetrics4);
                long j2 = this.counter;
                MemoryMetrics memoryMetrics5 = this.avgMemoryMetrics;
                if (memoryMetrics5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avgMemoryMetrics");
                    memoryMetrics5 = null;
                }
                RLog.i("MemoryStats", "### Memory Stats collect sample counter: " + j2 + " with stats: " + memoryMetrics5, (Throwable) null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    public MemoryMetrics getAvgQualityMetric() {
        MemoryMetrics memoryMetrics = this.avgMemoryMetrics;
        if (memoryMetrics != null) {
            return memoryMetrics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avgMemoryMetrics");
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    /* JADX INFO: renamed from: getMaxQualityMetric, reason: from getter */
    public MemoryMetrics getMaxMemoryMetrics() {
        return this.maxMemoryMetrics;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    public MemoryMetrics getQualityMetric() {
        MemoryMetrics memoryMetrics = this.curMemoryMetrics;
        if (memoryMetrics != null) {
            return memoryMetrics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("curMemoryMetrics");
        return null;
    }
}
