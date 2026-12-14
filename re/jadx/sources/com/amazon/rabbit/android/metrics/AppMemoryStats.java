package com.amazon.rabbit.android.metrics;

import android.app.ActivityManager;
import android.os.Debug;
import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppMemoryStats.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010#\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR \u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR \u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR \u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/metrics/AppMemoryStats;", "", "activityManager", "Landroid/app/ActivityManager;", "<init>", "(Landroid/app/ActivityManager;)V", "value", "", "javaHeap", "getJavaHeap", "()D", "freeJavaHeap", "getFreeJavaHeap", "allocatedJavaHeap", "getAllocatedJavaHeap", "usedJavaHeap", "getUsedJavaHeap", "nativeHeap", "getNativeHeap", "nativeHeapFree", "getNativeHeapFree", "nativeHeapAllocated", "getNativeHeapAllocated", "nativeUsedHeap", "getNativeUsedHeap", "isLowMemoryDevice", "", "()Z", "isLargeHeapEnabled", "getTotalMemory", "", "mi", "Landroid/app/ActivityManager$MemoryInfo;", "getAvailableMemory", "isRunningOutOfMemory", "getTotalAppMemory", "Landroid/os/Debug$MemoryInfo;", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AppMemoryStats {
    private static final double KB;
    private static final double MB;
    private final ActivityManager activityManager;
    private double allocatedJavaHeap;
    private double freeJavaHeap;
    private final boolean isLargeHeapEnabled;
    private final boolean isLowMemoryDevice;
    private double javaHeap;
    private double nativeHeap;
    private double nativeHeapAllocated;
    private double nativeHeapFree;
    private double nativeUsedHeap;
    private double usedJavaHeap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AppMemoryStats.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/metrics/AppMemoryStats$Companion;", "", "<init>", "()V", "KB", "", "getKB", "()D", "MB", "getMB", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double getKB() {
            return AppMemoryStats.KB;
        }

        public final double getMB() {
            return AppMemoryStats.MB;
        }
    }

    static {
        double dPow = Math.pow(2.0d, 10);
        KB = dPow;
        MB = Math.pow(dPow, 2);
    }

    @Inject
    public AppMemoryStats(ActivityManager activityManager) {
        Intrinsics.checkNotNullParameter(activityManager, "activityManager");
        this.activityManager = activityManager;
        this.isLowMemoryDevice = activityManager.isLowRamDevice();
        this.isLargeHeapEnabled = activityManager.getLargeMemoryClass() == ((int) getJavaHeap());
    }

    public static /* synthetic */ long getAvailableMemory$default(AppMemoryStats appMemoryStats, ActivityManager.MemoryInfo memoryInfo, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAvailableMemory");
        }
        if ((i2 & 1) != 0) {
            memoryInfo = new ActivityManager.MemoryInfo();
        }
        return appMemoryStats.getAvailableMemory(memoryInfo);
    }

    public static /* synthetic */ long getTotalAppMemory$default(AppMemoryStats appMemoryStats, Debug.MemoryInfo memoryInfo, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTotalAppMemory");
        }
        if ((i2 & 1) != 0) {
            memoryInfo = new Debug.MemoryInfo();
        }
        return appMemoryStats.getTotalAppMemory(memoryInfo);
    }

    public static /* synthetic */ long getTotalMemory$default(AppMemoryStats appMemoryStats, ActivityManager.MemoryInfo memoryInfo, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTotalMemory");
        }
        if ((i2 & 1) != 0) {
            memoryInfo = new ActivityManager.MemoryInfo();
        }
        return appMemoryStats.getTotalMemory(memoryInfo);
    }

    public static /* synthetic */ boolean isRunningOutOfMemory$default(AppMemoryStats appMemoryStats, ActivityManager.MemoryInfo memoryInfo, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isRunningOutOfMemory");
        }
        if ((i2 & 1) != 0) {
            memoryInfo = new ActivityManager.MemoryInfo();
        }
        return appMemoryStats.isRunningOutOfMemory(memoryInfo);
    }

    public final double getAllocatedJavaHeap() {
        return Runtime.getRuntime().totalMemory() / MB;
    }

    public final long getAvailableMemory(ActivityManager.MemoryInfo mi) {
        Intrinsics.checkNotNullParameter(mi, "mi");
        this.activityManager.getMemoryInfo(mi);
        return mi.availMem / ((long) MB);
    }

    public final double getFreeJavaHeap() {
        return Runtime.getRuntime().freeMemory() / MB;
    }

    public final double getJavaHeap() {
        return Runtime.getRuntime().maxMemory() / MB;
    }

    public final double getNativeHeap() {
        return Debug.getNativeHeapSize() / MB;
    }

    public final double getNativeHeapAllocated() {
        return Debug.getNativeHeapAllocatedSize() / MB;
    }

    public final double getNativeHeapFree() {
        return Debug.getNativeHeapFreeSize() / MB;
    }

    public final double getNativeUsedHeap() {
        return getNativeHeapAllocated() - getNativeHeapFree();
    }

    public final long getTotalAppMemory(Debug.MemoryInfo mi) {
        Intrinsics.checkNotNullParameter(mi, "mi");
        Debug.getMemoryInfo(mi);
        return ((long) mi.getTotalPss()) / ((long) KB);
    }

    public final long getTotalMemory(ActivityManager.MemoryInfo mi) {
        Intrinsics.checkNotNullParameter(mi, "mi");
        this.activityManager.getMemoryInfo(mi);
        return mi.totalMem / ((long) MB);
    }

    public final double getUsedJavaHeap() {
        return getAllocatedJavaHeap() - getFreeJavaHeap();
    }

    /* JADX INFO: renamed from: isLargeHeapEnabled, reason: from getter */
    public final boolean getIsLargeHeapEnabled() {
        return this.isLargeHeapEnabled;
    }

    /* JADX INFO: renamed from: isLowMemoryDevice, reason: from getter */
    public final boolean getIsLowMemoryDevice() {
        return this.isLowMemoryDevice;
    }

    public final boolean isRunningOutOfMemory(ActivityManager.MemoryInfo mi) {
        Intrinsics.checkNotNullParameter(mi, "mi");
        this.activityManager.getMemoryInfo(mi);
        return mi.lowMemory;
    }
}
