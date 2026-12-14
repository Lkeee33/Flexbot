package com.amazon.client.metrics.common;

import com.amazon.client.metrics.common.clickstream.GenericClickStreamMetricEvent;

/* JADX INFO: loaded from: classes23.dex */
public interface MetricsFactory {
    ClickStreamMetricsEvent createClickStreamMetricEvent(String str, String str2);

    ClickStreamMetricsEvent createClickStreamMetricEvent(String str, String str2, MetricEventType metricEventType);

    ClickStreamMetricsEvent createClickStreamMetricEvent(String str, String str2, MetricEventType metricEventType, boolean z2);

    GenericClickStreamMetricEvent createClickStreamWeblabTrigger(String str, String str2, String str3, String str4);

    MetricEvent createConcurrentMetricEvent(String str, String str2);

    MetricEvent createConcurrentMetricEvent(String str, String str2, MetricEventType metricEventType);

    MetricEvent createConcurrentMetricEvent(String str, String str2, MetricEventType metricEventType, boolean z2);

    MetricEvent createMetricEvent(String str, String str2);

    MetricEvent createMetricEvent(String str, String str2, MetricEventType metricEventType);

    MetricEvent createMetricEvent(String str, String str2, MetricEventType metricEventType, boolean z2);

    String getSessionID();

    void record(MetricEvent metricEvent);

    @Deprecated
    void record(MetricEvent metricEvent, Priority priority);

    void record(MetricEvent metricEvent, Priority priority, Channel channel);
}
