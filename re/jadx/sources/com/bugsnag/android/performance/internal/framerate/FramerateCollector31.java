package com.bugsnag.android.performance.internal.framerate;

import android.view.FrameMetrics;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FramerateCollector.kt */
/* JADX INFO: loaded from: classes27.dex */
@RequiresApi(31)
public final class FramerateCollector31 extends FramerateCollector {
    @Override // com.bugsnag.android.performance.internal.framerate.FramerateCollector
    public final long getDeadline(FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "<this>");
        return frameMetrics.getMetric(13);
    }

    @Override // com.bugsnag.android.performance.internal.framerate.FramerateCollector
    public final long getFrameStart(FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "<this>");
        return frameMetrics.getMetric(10);
    }
}
