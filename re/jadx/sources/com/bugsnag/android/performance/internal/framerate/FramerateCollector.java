package com.bugsnag.android.performance.internal.framerate;

import android.os.SystemClock;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FramerateCollector.kt */
/* JADX INFO: loaded from: classes27.dex */
@RequiresApi(24)
public abstract class FramerateCollector implements Window.OnFrameMetricsAvailableListener {
    public static final Companion Companion = new Companion(0);
    public static final float FPS_60 = 60.0f;
    public static final float FPS_MAX = 200.0f;
    public static final float FPS_MIN = 30.0f;
    public static final long FROZEN_FRAME_TIME = 700000000;
    public static final long NANOS_IN_MS = 1000000;
    public static final long ONE_SECOND_MS = 1000;
    public static final double SLOW_FRAME_ADJUSTMENT = 1.05d;
    public final FramerateMetricsContainer metricsContainer;
    public long previousFrameTime;

    /* JADX INFO: compiled from: FramerateCollector.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/performance/internal/framerate/FramerateCollector$Companion;", "", "()V", "FPS_60", "", "FPS_MAX", "FPS_MIN", "FROZEN_FRAME_TIME", "", "NANOS_IN_MS", "ONE_SECOND_MS", "SLOW_FRAME_ADJUSTMENT", "", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public FramerateCollector(FramerateMetricsContainer metricsContainer) {
        Intrinsics.checkNotNullParameter(metricsContainer, "metricsContainer");
        this.metricsContainer = metricsContainer;
    }

    public abstract long getDeadline(FrameMetrics frameMetrics);

    public abstract long getFrameStart(FrameMetrics frameMetrics);

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i2) {
        TimestampPairBuffer timestampPairBuffer;
        int i3;
        long[] jArr;
        long j2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        long frameStart = getFrameStart(frameMetrics);
        if (frameStart < this.previousFrameTime) {
            return;
        }
        Intrinsics.checkNotNullParameter(frameMetrics, "<this>");
        if (frameMetrics.getMetric(9) != 0) {
            this.previousFrameTime = frameStart;
            return;
        }
        long j3 = 1;
        this.metricsContainer.totalMetricsCount++;
        Intrinsics.checkNotNullParameter(frameMetrics, "<this>");
        boolean z2 = true;
        char c2 = 2;
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        if (metric >= ((long) (getDeadline(frameMetrics) * 1.05d))) {
            if (metric >= FROZEN_FRAME_TIME) {
                long jNanoTime = (frameStart - System.nanoTime()) + SystemClock.elapsedRealtimeNanos();
                FramerateMetricsContainer framerateMetricsContainer = this.metricsContainer;
                long j4 = jNanoTime - metric;
                while (true) {
                    timestampPairBuffer = framerateMetricsContainer.frozenFrames;
                    char c3 = c2;
                    i3 = timestampPairBuffer.index;
                    boolean z3 = z2;
                    jArr = timestampPairBuffer.timestamps;
                    j2 = j3;
                    if (i3 < jArr.length) {
                        break;
                    }
                    TimestampPairBuffer timestampPairBuffer2 = new TimestampPairBuffer(0);
                    framerateMetricsContainer.frozenFrames.next = timestampPairBuffer2;
                    framerateMetricsContainer.frozenFrames = timestampPairBuffer2;
                    c2 = c3;
                    z2 = z3;
                    j3 = j2;
                }
                int i4 = i3 + 1;
                timestampPairBuffer.index = i4;
                jArr[i3] = j4;
                timestampPairBuffer.index = i3 + 2;
                jArr[i4] = jNanoTime;
                framerateMetricsContainer.frozenFrameCount += j2;
            } else {
                this.metricsContainer.slowFrameCount++;
            }
        }
        this.metricsContainer.totalFrameCount += (long) (i2 + 1);
        this.previousFrameTime = frameStart + metric;
    }
}
