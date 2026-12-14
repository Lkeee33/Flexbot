package com.bugsnag.android.performance.internal.metrics;

import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;

/* JADX INFO: compiled from: CpuMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/performance/internal/metrics/SystemConfig;", "", "<init>", "()V", "", "_clockTickHz", "D", "", "numCores", "I", "getNumCores", "()I", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SystemConfig {
    private static double _clockTickHz;
    public static final SystemConfig INSTANCE = new SystemConfig();
    private static final int numCores = Math.max((int) Os.sysconf(OsConstants._SC_NPROCESSORS_CONF), 1);

    static {
        _clockTickHz = 100.0d;
        _clockTickHz = Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    private SystemConfig() {
    }

    public static double getClockTickHz() {
        return _clockTickHz;
    }

    public static int getNumCores() {
        return numCores;
    }
}
