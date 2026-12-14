package com.bugsnag.android;

import android.os.Looper;

/* JADX INFO: compiled from: AppHangConfiguration.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/AppHangConfiguration;", "", "<init>", "()V", "Companion", "bugsnag-plugin-android-apphang_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppHangConfiguration {
    public static final long DEFAULT_APP_HANG_THRESHOLD = 3000;
    public static final long DEFAULT_SAMPLING_INTERVAL = 50;
    public final long appHangThresholdMillis;
    public final long stackSamplingIntervalMillis;
    public final Long stackSamplingThresholdMillis;
    public final Looper watchedLooper;

    public AppHangConfiguration() {
        this(3000L, 62);
    }

    public AppHangConfiguration(long j2, int i2) {
        Looper mainLooper = Looper.getMainLooper();
        Long l2 = (i2 & 4) != 0 ? null : 1000L;
        this.appHangThresholdMillis = j2;
        this.watchedLooper = mainLooper;
        this.stackSamplingThresholdMillis = l2;
        this.stackSamplingIntervalMillis = 50L;
    }
}
