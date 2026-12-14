package com.bugsnag.android.performance.internal.metrics;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.internal.SpanImpl;

/* JADX INFO: compiled from: MetricSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface MetricSource<T> {
    T createStartMetrics();

    void endMetrics(Object obj, SpanImpl spanImpl);
}
