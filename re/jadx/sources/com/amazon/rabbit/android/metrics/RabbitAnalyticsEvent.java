package com.amazon.rabbit.android.metrics;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes28.dex */
public class RabbitAnalyticsEvent implements AnalyticsEvent {
    private final String eventType;
    private final Map<String, String> attributes = new ConcurrentHashMap();
    private final Map<String, Double> metrics = new ConcurrentHashMap();

    public RabbitAnalyticsEvent(String str) {
        this.eventType = str;
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public void addAttribute(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 != null) {
            this.attributes.put(str, str2);
        } else {
            this.attributes.remove(str);
        }
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public void addMetric(String str, Double d2) {
        if (str == null) {
            return;
        }
        if (d2 != null) {
            this.metrics.put(str, d2);
        } else {
            this.metrics.remove(str);
        }
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public Map<String, String> getAllAttributes() {
        return Collections.unmodifiableMap(this.attributes);
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public Map<String, Double> getAllMetrics() {
        return Collections.unmodifiableMap(this.metrics);
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public String getAttribute(String str) {
        if (str != null) {
            return this.attributes.get(str);
        }
        return null;
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public String getEventType() {
        return this.eventType;
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public Double getMetric(String str) {
        if (str != null) {
            return this.metrics.get(str);
        }
        return null;
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public boolean hasAttribute(String str) {
        return str != null && this.attributes.containsKey(str);
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public boolean hasMetric(String str) {
        return str != null && this.metrics.containsKey(str);
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public AnalyticsEvent withAttribute(String str, String str2) {
        addAttribute(str, str2);
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.AnalyticsEvent
    public AnalyticsEvent withMetric(String str, Double d2) {
        addMetric(str, d2);
        return this;
    }
}
