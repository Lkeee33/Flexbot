package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event;

import android.util.Log;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.idresolver.Id;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.StringUtil;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class EventConstraintDecorator implements InternalEvent {
    static final int MAX_EVENT_ATTRIBUTE_METRIC_KEY_LENGTH = 40;
    static final int MAX_EVENT_ATTRIBUTE_VALUE_LENGTH = 200;
    static final int MAX_NUM_OF_METRICS_AND_ATTRIBUTES = 50;
    private static final String TAG = "EventConstraintDecorator";
    private final AtomicInteger currentNumOfAttributesAndMetrics = new AtomicInteger(0);
    private final InternalEvent decoratedEvent;
    private final int maxAttributesAndMetrics;

    public static class Pair<T, U> {
        private T key;
        private U value;

        public Pair(T t2, U u2) {
            this.key = t2;
            this.value = u2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public T getKey() {
            return this.key;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public U getValue() {
            return this.value;
        }
    }

    public EventConstraintDecorator(InternalEvent internalEvent, int i2) {
        this.decoratedEvent = internalEvent;
        this.maxAttributesAndMetrics = i2;
    }

    public static EventConstraintDecorator newInstance(InternalEvent internalEvent) {
        return new EventConstraintDecorator(internalEvent, 50);
    }

    private static Pair<String, String> processAttribute(String str, String str2) {
        String strClipString = StringUtil.clipString(str, 40, false);
        if (strClipString.length() < str.length()) {
            Log.w(TAG, "The attribute key has been trimmed to a length of 40 characters");
        }
        String strClipString2 = StringUtil.clipString(str2, 200, false);
        if (strClipString2.length() < str2.length()) {
            Log.w(TAG, "The attribute value has been trimmed to a length of 200 characters");
        }
        return new Pair<>(strClipString, strClipString2);
    }

    private static Pair<String, Double> processMetric(String str, Double d2) {
        String strClipString = StringUtil.clipString(str, 40, false);
        if (strClipString.length() < str.length()) {
            Log.w(TAG, "The metric key has been trimmed to a length of 40 characters");
        }
        return new Pair<>(strClipString, d2);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public synchronized void addAttribute(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                if (this.currentNumOfAttributesAndMetrics.get() < this.maxAttributesAndMetrics && !this.decoratedEvent.hasAttribute(str)) {
                    Pair<String, String> pairProcessAttribute = processAttribute(str, str2);
                    this.decoratedEvent.addAttribute((String) pairProcessAttribute.getKey(), (String) pairProcessAttribute.getValue());
                    this.currentNumOfAttributesAndMetrics.incrementAndGet();
                } else if (this.decoratedEvent.hasAttribute(str)) {
                    Pair<String, String> pairProcessAttribute2 = processAttribute(str, str2);
                    this.decoratedEvent.addAttribute((String) pairProcessAttribute2.getKey(), (String) pairProcessAttribute2.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public synchronized void addMetric(String str, Double d2) {
        if (str != null && d2 != null) {
            try {
                if (this.currentNumOfAttributesAndMetrics.get() < this.maxAttributesAndMetrics && !this.decoratedEvent.hasMetric(str)) {
                    Pair<String, Double> pairProcessMetric = processMetric(str, d2);
                    this.decoratedEvent.addMetric((String) pairProcessMetric.getKey(), (Double) pairProcessMetric.getValue());
                    this.currentNumOfAttributesAndMetrics.incrementAndGet();
                } else if (this.decoratedEvent.hasMetric(str)) {
                    Pair<String, Double> pairProcessMetric2 = processMetric(str, d2);
                    this.decoratedEvent.addMetric((String) pairProcessMetric2.getKey(), (Double) pairProcessMetric2.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public ClientContext createClientContext(String str) {
        return this.decoratedEvent.createClientContext(str);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public Map<String, String> getAllAttributes() {
        return this.decoratedEvent.getAllAttributes();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public Map<String, Double> getAllMetrics() {
        return this.decoratedEvent.getAllMetrics();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public String getAttribute(String str) {
        return this.decoratedEvent.getAttribute(str);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public Long getEventTimestamp() {
        return this.decoratedEvent.getEventTimestamp();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public String getEventType() {
        return this.decoratedEvent.getEventType();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public Double getMetric(String str) {
        return this.decoratedEvent.getMetric(str);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public String getSdkName() {
        return this.decoratedEvent.getSdkName();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public String getSdkVersion() {
        return this.decoratedEvent.getSdkVersion();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public Long getSessionDuration() {
        return this.decoratedEvent.getSessionDuration();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public String getSessionId() {
        return this.decoratedEvent.getSessionId();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public long getSessionStart() {
        return this.decoratedEvent.getSessionStart();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public Long getSessionStop() {
        return this.decoratedEvent.getSessionStop();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent
    public Id getUniqueId() {
        return this.decoratedEvent.getUniqueId();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public boolean hasAttribute(String str) {
        return this.decoratedEvent.hasAttribute(str);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public boolean hasMetric(String str) {
        return this.decoratedEvent.hasMetric(str);
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.JSONSerializable
    public JSONObject toJSONObject() {
        return this.decoratedEvent.toJSONObject();
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public AnalyticsEvent withAttribute(String str, String str2) {
        addAttribute(str, str2);
        return this.decoratedEvent;
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent
    public AnalyticsEvent withMetric(String str, Double d2) {
        addMetric(str, d2);
        return this.decoratedEvent;
    }
}
