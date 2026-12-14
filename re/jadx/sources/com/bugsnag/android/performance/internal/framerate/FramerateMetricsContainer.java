package com.bugsnag.android.performance.internal.framerate;

import kotlin.Metadata;

/* JADX INFO: compiled from: FramerateMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/framerate/FramerateMetricsContainer;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FramerateMetricsContainer {
    public volatile long frozenFrameCount;
    public TimestampPairBuffer frozenFrames = new TimestampPairBuffer(0);
    public volatile long slowFrameCount;
    public volatile long totalFrameCount;
    public volatile long totalMetricsCount;

    public final FramerateMetricsSnapshot snapshot() {
        while (true) {
            long j2 = this.totalMetricsCount;
            long j3 = this.totalFrameCount;
            long j4 = this.slowFrameCount;
            long j5 = this.frozenFrameCount;
            if (j3 == this.totalFrameCount && j2 == this.totalMetricsCount) {
                TimestampPairBuffer timestampPairBuffer = this.frozenFrames;
                return new FramerateMetricsSnapshot(j4, j5, j3, timestampPairBuffer, timestampPairBuffer.index);
            }
        }
    }
}
