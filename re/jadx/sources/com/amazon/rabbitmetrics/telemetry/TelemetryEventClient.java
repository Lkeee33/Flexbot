package com.amazon.rabbitmetrics.telemetry;

/* JADX INFO: loaded from: classes17.dex */
public interface TelemetryEventClient<EventType, AttributeType, MetricType> {
    long getDiskBytesUsed();

    void recordEventSync(TelemetryEvent<EventType, AttributeType, MetricType> telemetryEvent);

    void submitEventsSync();
}
