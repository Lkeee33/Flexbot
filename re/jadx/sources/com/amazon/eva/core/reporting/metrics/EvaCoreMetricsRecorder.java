package com.amazon.eva.core.reporting.metrics;

import com.amazon.eva.core.interfaces.MetricsConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EvaCoreMetricsRecorder.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/reporting/metrics/EvaCoreMetricsRecorder;", "", "recordMetric", "", "event", "Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;", "metricsConfig", "Lcom/amazon/eva/core/interfaces/MetricsConfiguration;", "(Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;Lcom/amazon/eva/core/interfaces/MetricsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EvaCoreMetricsRecorder {
    Object recordMetric(EvaCoreEvent evaCoreEvent, MetricsConfiguration metricsConfiguration, Continuation<? super Unit> continuation);
}
