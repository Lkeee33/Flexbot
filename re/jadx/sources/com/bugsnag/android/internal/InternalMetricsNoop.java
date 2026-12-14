package com.bugsnag.android.internal;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: InternalMetricsNoop.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/internal/InternalMetricsNoop;", "Lcom/bugsnag/android/internal/InternalMetrics;", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InternalMetricsNoop implements InternalMetrics {
    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void notifyAddCallback(String str) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void notifyRemoveCallback(String str) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void setBreadcrumbTrimMetrics(int i2, int i3) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void setCallbackCounts(HashMap map) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void setConfigDifferences(Map<String, ? extends Object> map) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final void setMetadataTrimMetrics(int i2, int i3) {
    }

    @Override // com.bugsnag.android.internal.InternalMetrics
    public final Map<String, Object> toJsonableMap() {
        return MapsKt__MapsKt.emptyMap();
    }
}
