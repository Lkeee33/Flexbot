package com.bugsnag.android.performance.internal.framerate;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FramerateMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class FramerateMetricsSnapshot {
    public final int firstFrozenFrameIndex;
    public final long frozenFrameCount;
    public final TimestampPairBuffer frozenFrames;
    public final long slowFrameCount;
    public final long totalFrameCount;

    public FramerateMetricsSnapshot(long j2, long j3, long j4, TimestampPairBuffer frozenFrames, int i2) {
        Intrinsics.checkNotNullParameter(frozenFrames, "frozenFrames");
        this.slowFrameCount = j2;
        this.frozenFrameCount = j3;
        this.totalFrameCount = j4;
        this.frozenFrames = frozenFrames;
        this.firstFrozenFrameIndex = i2;
    }
}
