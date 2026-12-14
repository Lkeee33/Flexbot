package com.amazon.rabbitmessagebroker;

import android.os.SystemClock;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes17.dex */
class MessageBusEvent {
    final EventNames eventType;
    private final Map<EventAttributes, String> attributes = new HashMap();
    private final Map<EventMetrics, Number> metrics = new HashMap();
    private final Map<EventMetrics, Long> uptimeTimers = new HashMap();
    private final Map<EventMetrics, Long> realtimeTimers = new HashMap();

    public MessageBusEvent(EventNames eventNames) {
        this.eventType = eventNames;
    }

    public void addAttribute(EventAttributes eventAttributes, String str) {
        this.attributes.put(eventAttributes, str);
    }

    public void addMetric(EventMetrics eventMetrics, Number number) {
        this.metrics.put(eventMetrics, number);
    }

    public Map<EventAttributes, String> getAttributes() {
        return this.attributes;
    }

    public Map<EventMetrics, Number> getMetrics() {
        return this.metrics;
    }

    public void incrementMetric(EventMetrics eventMetrics, Number number) {
        this.metrics.put(eventMetrics, Integer.valueOf(number.intValue() + (this.metrics.containsKey(eventMetrics) ? this.metrics.get(eventMetrics).intValue() : 0)));
    }

    public void startRealtimeTimer(EventMetrics eventMetrics) {
        this.realtimeTimers.put(eventMetrics, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public void startUptimeTimer(EventMetrics eventMetrics) {
        this.uptimeTimers.put(eventMetrics, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public void stopRealtimeTimer(EventMetrics eventMetrics) {
        Long l2 = this.realtimeTimers.get(eventMetrics);
        if (l2 != null) {
            this.metrics.put(eventMetrics, Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()));
        }
    }

    public void stopTimers() {
        Iterator<EventMetrics> it = this.uptimeTimers.keySet().iterator();
        while (it.hasNext()) {
            stopUptimeTimer(it.next());
        }
        Iterator<EventMetrics> it2 = this.realtimeTimers.keySet().iterator();
        while (it2.hasNext()) {
            stopRealtimeTimer(it2.next());
        }
    }

    public void stopUptimeTimer(EventMetrics eventMetrics) {
        Long l2 = this.uptimeTimers.get(eventMetrics);
        if (l2 != null) {
            this.metrics.put(eventMetrics, Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()));
        }
    }
}
