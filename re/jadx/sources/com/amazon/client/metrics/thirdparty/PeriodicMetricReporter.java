package com.amazon.client.metrics.thirdparty;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes23.dex */
public interface PeriodicMetricReporter {
    MetricEvent createTrackedMetricEvent(String str, String str2);

    MetricEvent createTrackedMetricEvent(String str, String str2, MetricEventType metricEventType);

    MetricEvent getMetricEvent();

    void shutdown();

    void startRecordingPeriodically(long j2, TimeUnit timeUnit);

    void stopTrackingMetricEvent(MetricEvent metricEvent);
}
