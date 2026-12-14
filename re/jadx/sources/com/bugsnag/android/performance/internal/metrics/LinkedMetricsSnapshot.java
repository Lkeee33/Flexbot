package com.bugsnag.android.performance.internal.metrics;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import com.bugsnag.android.performance.internal.SpanImpl;
import com.bugsnag.android.performance.internal.metrics.LinkedMetricsSnapshot;
import kotlin.Metadata;

/* JADX INFO: compiled from: AbstractSampledMetricsSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/performance/internal/metrics/LinkedMetricsSnapshot;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class LinkedMetricsSnapshot<T extends LinkedMetricsSnapshot<T>> {
    public SpanImpl.ConditionImpl blocking;
    public T next;
    public SpanImpl target;
}
