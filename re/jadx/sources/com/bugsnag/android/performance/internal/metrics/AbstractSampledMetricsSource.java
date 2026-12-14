package com.bugsnag.android.performance.internal.metrics;

import com.bugsnag.android.performance.internal.SpanImpl;
import com.bugsnag.android.performance.internal.metrics.LinkedMetricsSnapshot;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractSampledMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
public abstract class AbstractSampledMetricsSource<T extends LinkedMetricsSnapshot<T>> implements SampledMetricSource<T> {
    public final AtomicReference<T> awaitingNextSample = new AtomicReference<>(null);

    public abstract void captureSample();

    @Override // com.bugsnag.android.performance.internal.metrics.MetricSource
    public final void endMetrics(Object obj, SpanImpl span) {
        AtomicReference<T> atomicReference;
        T t2;
        LinkedMetricsSnapshot startMetrics = (LinkedMetricsSnapshot) obj;
        Intrinsics.checkNotNullParameter(startMetrics, "startMetrics");
        Intrinsics.checkNotNullParameter(span, "span");
        startMetrics.target = span;
        startMetrics.blocking = span.block(1000 * ((long) 2));
        do {
            atomicReference = this.awaitingNextSample;
            t2 = atomicReference.get();
            startMetrics.next = t2;
        } while (!atomicReference.compareAndSet(t2, (T) startMetrics));
    }

    public abstract void populatedWaitingTargets();

    @Override // java.lang.Runnable
    public void run() {
        captureSample();
        populatedWaitingTargets();
    }
}
