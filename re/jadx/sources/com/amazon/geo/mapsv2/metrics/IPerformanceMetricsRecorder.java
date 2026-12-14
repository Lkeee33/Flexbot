package com.amazon.geo.mapsv2.metrics;

import com.amazon.geo.mapsv2.internal.mapbox.IMetricRecorder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IPerformanceMetricsRecorder.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/IPerformanceMetricsRecorder;", "", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "metricRecorder", "Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPerformanceMetricsRecorder {
    Object start(Continuation<? super Unit> continuation);

    void stop(IMetricRecorder metricRecorder);
}
