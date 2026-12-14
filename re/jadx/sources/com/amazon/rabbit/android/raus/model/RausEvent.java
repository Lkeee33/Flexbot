package com.amazon.rabbit.android.raus.model;

import android.os.SystemClock;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RausEvent.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000bJ\u0016\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000eJ\u0016\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000eJ\u0006\u0010\u001f\u001a\u00020\u0013J\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0!J\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/raus/model/RausEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "<init>", "(Lcom/amazon/rabbitmobilemetrics/keys/EventNames;)V", "getEventType", "()Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", MessageBusConstant.ATTRIBUTES, "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "", "metrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "uptimeTimers", "", "realtimeTimers", "startUptimeTimer", "", "metricName", "startRealtimeTimer", "stopUptimeTimer", "stopRealtimeTimer", "addAttribute", "attribute", "value", "addMetric", "metric", "incrementMetric", "count", "stopTimers", "getMetrics", "", "getAttributes", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RausEvent {
    private final Map<EventAttributes, String> attributes;
    private final EventNames eventType;
    private final Map<EventMetrics, Number> metrics;
    private final Map<EventMetrics, Long> realtimeTimers;
    private final Map<EventMetrics, Long> uptimeTimers;

    public RausEvent(EventNames eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eventType = eventType;
        this.attributes = new LinkedHashMap();
        this.metrics = new LinkedHashMap();
        this.uptimeTimers = new LinkedHashMap();
        this.realtimeTimers = new LinkedHashMap();
    }

    public final void addAttribute(EventAttributes attribute, String value) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(value, "value");
        this.attributes.put(attribute, value);
    }

    public final void addMetric(EventMetrics metric, Number value) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(value, "value");
        this.metrics.put(metric, value);
    }

    public final Map<EventAttributes, String> getAttributes() {
        return this.attributes;
    }

    public final EventNames getEventType() {
        return this.eventType;
    }

    public final Map<EventMetrics, Number> getMetrics() {
        return this.metrics;
    }

    public final void incrementMetric(EventMetrics metric, Number count) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(count, "count");
        if (this.metrics.containsKey(metric)) {
            Number number = this.metrics.get(metric);
            Intrinsics.checkNotNull(number);
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        this.metrics.put(metric, Integer.valueOf(count.intValue() + iIntValue));
    }

    public final void startRealtimeTimer(EventMetrics metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        this.realtimeTimers.put(metricName, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void startUptimeTimer(EventMetrics metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        this.uptimeTimers.put(metricName, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public final void stopRealtimeTimer(EventMetrics metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Long l2 = this.realtimeTimers.get(metricName);
        if (l2 != null) {
            this.metrics.put(metricName, Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()));
        }
    }

    public final void stopTimers() {
        Iterator<EventMetrics> it = this.uptimeTimers.keySet().iterator();
        while (it.hasNext()) {
            stopUptimeTimer(it.next());
        }
        Iterator<EventMetrics> it2 = this.realtimeTimers.keySet().iterator();
        while (it2.hasNext()) {
            stopRealtimeTimer(it2.next());
        }
    }

    public final void stopUptimeTimer(EventMetrics metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Long l2 = this.uptimeTimers.get(metricName);
        if (l2 != null) {
            this.metrics.put(metricName, Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()));
        }
    }
}
