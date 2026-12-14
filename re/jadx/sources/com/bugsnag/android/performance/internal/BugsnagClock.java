package com.bugsnag.android.performance.internal;

import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.time.Instant;
import kotlin.Metadata;

/* JADX INFO: compiled from: BugsnagClock.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/bugsnag/android/performance/internal/BugsnagClock;", "", "<init>", "()V", "", "NANOS_IN_MILLIS", "J", "bootTimeNano", "getBootTimeNano", "()J", "getBootTimeNano$annotations", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class BugsnagClock {
    public static final BugsnagClock INSTANCE = new BugsnagClock();
    private static final long NANOS_IN_MILLIS = 1000000;
    private static final long bootTimeNano;

    static {
        long jMax;
        try {
            Instant instant = SystemClock.currentGnssTimeClock().instant();
            jMax = (instant.toEpochMilli() + ((long) instant.getNano())) - SystemClock.elapsedRealtimeNanos();
            if (jMax <= 0) {
                jMax = Math.max((System.currentTimeMillis() * 1000000) - SystemClock.elapsedRealtimeNanos(), 0L);
            }
        } catch (Exception unused) {
        }
        bootTimeNano = jMax;
    }

    private BugsnagClock() {
    }

    public static long currentUnixNanoTime() {
        return SystemClock.elapsedRealtimeNanos() + bootTimeNano;
    }

    public static long elapsedNanosToUnixTime(long j2) {
        return j2 + bootTimeNano;
    }

    @VisibleForTesting
    public static /* synthetic */ void getBootTimeNano$annotations() {
    }

    public static long unixNanoTimeToElapsedRealtime(long j2) {
        return j2 - bootTimeNano;
    }
}
