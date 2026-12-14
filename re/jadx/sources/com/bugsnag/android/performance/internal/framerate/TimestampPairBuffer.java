package com.bugsnag.android.performance.internal.framerate;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;

/* JADX INFO: compiled from: FramerateMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/performance/internal/framerate/TimestampPairBuffer;", "", "Companion", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class TimestampPairBuffer {
    public static final int DEFAULT_BUFFER_SIZE = 64;
    public int index;
    public TimestampPairBuffer next;
    public final long[] timestamps;

    public TimestampPairBuffer() {
        this(0);
    }

    public TimestampPairBuffer(int i2) {
        this.timestamps = new long[64];
    }
}
