package com.amazon.rabbit.android.log.metrics.mobileanalytics;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.util.SystemClockProvider;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes28.dex */
public class RabbitMetric implements IRabbitEvent {
    static final double RABBIT_METRIC_FAILURE = 0.0d;
    static final double RABBIT_METRIC_SUCCESS = 1.0d;
    private static final String TAG = "RabbitMetric";
    private static SystemClockProvider mSystemClockProvider = SystemClockProvider.getInstance();
    private MetricEvent mDcmMetric;
    private String mDcmTimerName;
    private boolean mDcmTimerRunning;
    private final Map<String, String> mEventAttributes;
    private final Map<String, Double> mEventMetrics;
    private String mEventName;
    private final Map<String, Timer> mTimerMetrics;

    public static class Timer {
        private long mStartTime;
        private boolean mTimerRunning;
        private long mTimerSum;

        private Timer() {
            this.mTimerSum = 0L;
            this.mStartTime = 0L;
        }

        public /* synthetic */ Timer(int i2) {
            this();
        }
    }

    public RabbitMetric(EventNames eventNames) {
        this(eventNames.toString());
    }

    @Deprecated
    public RabbitMetric(EventNames eventNames, String str) {
        this(eventNames.toString(), str);
    }

    public RabbitMetric(String str) {
        this.mEventAttributes = new LinkedHashMap();
        this.mEventMetrics = new LinkedHashMap();
        this.mTimerMetrics = new LinkedHashMap();
        this.mEventName = str;
    }

    @Deprecated
    public RabbitMetric(String str, String str2) {
        this.mEventAttributes = new LinkedHashMap();
        this.mEventMetrics = new LinkedHashMap();
        this.mTimerMetrics = new LinkedHashMap();
        this.mEventName = str;
        this.mDcmMetric = Metrics.createEvent(str2);
    }

    @VisibleForTesting
    public static void setSystemClockProvider(SystemClockProvider systemClockProvider) {
        mSystemClockProvider = systemClockProvider;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addAttribute(EventAttributes eventAttributes, String str) {
        return addAttribute(eventAttributes.toString(), str);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addAttribute(EventAttributes eventAttributes, List<String> list) {
        return addAttribute(eventAttributes, StringUtils.join(list, ", "));
    }

    public RabbitMetric addAttribute(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            this.mEventAttributes.put(str, str2);
        }
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public /* bridge */ /* synthetic */ IRabbitEvent addAttribute(EventAttributes eventAttributes, List list) {
        return addAttribute(eventAttributes, (List<String>) list);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addAttributes(@NonNull Map<EventAttributes, String> map) {
        for (Map.Entry<EventAttributes, String> entry : map.entrySet()) {
            addAttribute(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public /* bridge */ /* synthetic */ IRabbitEvent addAttributes(@NonNull Map map) {
        return addAttributes((Map<EventAttributes, String>) map);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addFailureMetric() {
        return addSuccessMetric(false);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addMetric(EventMetrics eventMetrics, Number number) {
        return addMetric(eventMetrics.toString(), number);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addMetric(EventMetrics eventMetrics, boolean z2) {
        return addMetric(eventMetrics, (Number) Double.valueOf(z2 ? 1.0d : 0.0d));
    }

    public RabbitMetric addMetric(String str, Number number) {
        this.mEventMetrics.put(str, number == null ? null : Double.valueOf(number.doubleValue()));
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addMetrics(@NonNull Map<EventMetrics, Number> map) {
        for (Map.Entry<EventMetrics, Number> entry : map.entrySet()) {
            addMetric(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public /* bridge */ /* synthetic */ IRabbitEvent addMetrics(@NonNull Map map) {
        return addMetrics((Map<EventMetrics, Number>) map);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addSuccessMetric() {
        return addSuccessMetric(true);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric addSuccessMetric(boolean z2) {
        Map<String, Double> map = this.mEventMetrics;
        EventMetrics eventMetrics = EventMetrics.SUCCESS;
        if (map.containsKey(eventMetrics.toString())) {
            RLog.i(TAG, "Overwriting %s metric for %s", z2 ? "success" : DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, this.mEventName);
        }
        this.mEventMetrics.put(eventMetrics.toString(), Double.valueOf(z2 ? 1.0d : 0.0d));
        return this;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof RabbitMetric;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public void clearData() {
        this.mEventAttributes.clear();
        this.mEventMetrics.clear();
        this.mTimerMetrics.clear();
        MetricEvent metricEvent = this.mDcmMetric;
        if (metricEvent != null) {
            metricEvent.clear();
            this.mDcmTimerName = null;
            this.mDcmTimerRunning = false;
        }
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public void clearTimer(EventMetrics eventMetrics) {
        clearTimer(eventMetrics.toString());
    }

    @VisibleForTesting
    public void clearTimer(String str) {
        this.mTimerMetrics.remove(str);
    }

    public RabbitMetric copy() {
        RabbitMetric rabbitMetric = new RabbitMetric(this.mEventName);
        rabbitMetric.mEventAttributes.putAll(this.mEventAttributes);
        rabbitMetric.mEventMetrics.putAll(this.mEventMetrics);
        rabbitMetric.mTimerMetrics.putAll(this.mTimerMetrics);
        MetricEvent metricEvent = this.mDcmMetric;
        if (metricEvent != null) {
            rabbitMetric.mDcmTimerName = this.mDcmTimerName;
            rabbitMetric.mDcmMetric = Metrics.createEvent(metricEvent.getSource());
            rabbitMetric.mDcmTimerRunning = this.mDcmTimerRunning;
        }
        return rabbitMetric;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RabbitMetric)) {
            return false;
        }
        RabbitMetric rabbitMetric = (RabbitMetric) obj;
        if (!rabbitMetric.canEqual(this) || this.mDcmTimerRunning != rabbitMetric.mDcmTimerRunning) {
            return false;
        }
        String str = this.mEventName;
        String str2 = rabbitMetric.mEventName;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        Map<String, String> map = this.mEventAttributes;
        Map<String, String> map2 = rabbitMetric.mEventAttributes;
        if (map != null ? !map.equals(map2) : map2 != null) {
            return false;
        }
        Map<String, Double> map3 = this.mEventMetrics;
        Map<String, Double> map4 = rabbitMetric.mEventMetrics;
        if (map3 != null ? !map3.equals(map4) : map4 != null) {
            return false;
        }
        Map<String, Timer> map5 = this.mTimerMetrics;
        Map<String, Timer> map6 = rabbitMetric.mTimerMetrics;
        if (map5 != null ? !map5.equals(map6) : map6 != null) {
            return false;
        }
        MetricEvent metricEvent = this.mDcmMetric;
        MetricEvent metricEvent2 = rabbitMetric.mDcmMetric;
        if (metricEvent != null ? !metricEvent.equals(metricEvent2) : metricEvent2 != null) {
            return false;
        }
        String str3 = this.mDcmTimerName;
        String str4 = rabbitMetric.mDcmTimerName;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    @VisibleForTesting
    public Map<String, String> getAllAttributes() {
        return new HashMap(this.mEventAttributes);
    }

    @VisibleForTesting
    public Map<String, Double> getAllMetrics() {
        return new HashMap(this.mEventMetrics);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public Map<EventAttributes, String> getAttributes() {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : this.mEventAttributes.entrySet()) {
            try {
                map.put(EventAttributes.valueOf(entry.getKey().toUpperCase()), entry.getValue());
            } catch (Exception unused) {
                Log.w(TAG, "Dropping unknown attribute: " + entry.getKey() + " from getAttributes()");
            }
        }
        return map;
    }

    @Deprecated
    public MetricEvent getDcmMetric() {
        return this.mDcmMetric;
    }

    public String getEventName() {
        return this.mEventName;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public Map<EventMetrics, Number> getMetrics() {
        HashMap map = new HashMap();
        for (Map.Entry<String, Double> entry : this.mEventMetrics.entrySet()) {
            try {
                map.put(EventMetrics.valueOf(entry.getKey().toUpperCase()), entry.getValue());
            } catch (Exception unused) {
                Log.w(TAG, "Dropping unknown metric: " + entry.getKey() + " from getMetrics()");
            }
        }
        return map;
    }

    public Map<String, Timer> getTimerMetrics() {
        return this.mTimerMetrics;
    }

    public int hashCode() {
        int i2 = this.mDcmTimerRunning ? 79 : 97;
        String str = this.mEventName;
        int iHashCode = ((i2 + 59) * 59) + (str == null ? 43 : str.hashCode());
        Map<String, String> map = this.mEventAttributes;
        int iHashCode2 = (iHashCode * 59) + (map == null ? 43 : map.hashCode());
        Map<String, Double> map2 = this.mEventMetrics;
        int iHashCode3 = (iHashCode2 * 59) + (map2 == null ? 43 : map2.hashCode());
        Map<String, Timer> map3 = this.mTimerMetrics;
        int iHashCode4 = (iHashCode3 * 59) + (map3 == null ? 43 : map3.hashCode());
        MetricEvent metricEvent = this.mDcmMetric;
        int i3 = iHashCode4 * 59;
        int iHashCode5 = metricEvent == null ? 43 : metricEvent.hashCode();
        String str2 = this.mDcmTimerName;
        return ((i3 + iHashCode5) * 59) + (str2 != null ? str2.hashCode() : 43);
    }

    @Deprecated
    public RabbitMetric incrementDcmCounter(String str, double d2) {
        MetricEvent metricEvent = this.mDcmMetric;
        if (metricEvent == null) {
            throw new RuntimeException("Cannot add dcm metric counter without providing a name");
        }
        metricEvent.incrementCounter(str, d2);
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public void incrementMetric(EventMetrics eventMetrics, Number number) {
        Double d2 = this.mEventMetrics.get(eventMetrics.toString());
        if (d2 == null) {
            this.mEventMetrics.put(eventMetrics.toString(), Double.valueOf(1.0d));
            RLog.w(TAG, "No metric called %s was available. Value was instantiated at 0, and incremented to 1", eventMetrics.toString());
        } else {
            this.mEventMetrics.put(eventMetrics.toString(), Double.valueOf(number.doubleValue() + d2.doubleValue()));
        }
    }

    @Deprecated
    public boolean isDcmTimerRunning() {
        return this.mDcmTimerRunning;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public boolean isTimerRunning(EventMetrics eventMetrics) {
        return isTimerRunning(eventMetrics.toString());
    }

    public boolean isTimerRunning(String str) {
        Timer timer = this.mTimerMetrics.get(str);
        if (timer == null) {
            return false;
        }
        return timer.mTimerRunning;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public void resumeTimer(EventMetrics eventMetrics) {
        resumeTimer(eventMetrics.toString());
    }

    @VisibleForTesting
    public void resumeTimer(String str) {
        if (!this.mTimerMetrics.containsKey(str)) {
            RLog.i(TAG, "attempted to resume timer when no timer was started");
            return;
        }
        Timer timer = this.mTimerMetrics.get(str);
        if (!timer.mTimerRunning) {
            timer.mStartTime = mSystemClockProvider.getCurrentTime();
        }
        timer.mTimerRunning = true;
    }

    @Deprecated
    public RabbitMetric startDcmTimer(String str) {
        MetricEvent metricEvent = this.mDcmMetric;
        if (metricEvent == null) {
            throw new RuntimeException("Cannot start dcm timer without providing a name");
        }
        this.mDcmTimerRunning = true;
        this.mDcmTimerName = str;
        metricEvent.startTimer(str);
        return this;
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric startTimer(EventMetrics eventMetrics) {
        startTimer(eventMetrics.toString());
        return this;
    }

    @VisibleForTesting
    public void startTimer(String str) {
        if (this.mTimerMetrics.containsKey(str)) {
            RLog.wtf(TAG, "attempted to start timer when timer was already started");
            return;
        }
        Timer timer = new Timer(0);
        timer.mStartTime = mSystemClockProvider.getCurrentTime();
        timer.mTimerRunning = true;
        this.mTimerMetrics.put(str, timer);
    }

    @Deprecated
    public void stopDcmTimer() {
        MetricEvent metricEvent = this.mDcmMetric;
        if (metricEvent == null) {
            throw new RuntimeException("Cannot start dcm timer without providing a name");
        }
        if (!this.mDcmTimerRunning) {
            RLog.wtf(TAG, "attempted to stop dcm timer when no timer was started");
        } else {
            this.mDcmTimerRunning = false;
            metricEvent.stopTimer(this.mDcmTimerName);
        }
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEvent
    public RabbitMetric stopTimer(EventMetrics eventMetrics) {
        stopTimer(eventMetrics.toString());
        return this;
    }

    @VisibleForTesting
    public void stopTimer(String str) {
        Timer timer = this.mTimerMetrics.get(str);
        if (timer == null) {
            RLog.wtf(TAG, "attempted to stop timer when no timer was started");
            return;
        }
        if (timer.mTimerRunning) {
            timer.mTimerSum = (mSystemClockProvider.getCurrentTime() - timer.mStartTime) + timer.mTimerSum;
        }
        timer.mTimerRunning = false;
        this.mEventMetrics.put(str, Double.valueOf(timer.mTimerSum));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RabbitMetric(mEventName=");
        sb.append(this.mEventName);
        sb.append(", mEventAttributes=");
        sb.append(this.mEventAttributes);
        sb.append(", mEventMetrics=");
        sb.append(this.mEventMetrics);
        sb.append(", mTimerMetrics=");
        sb.append(this.mTimerMetrics);
        sb.append(", mDcmMetric=");
        sb.append(this.mDcmMetric);
        sb.append(", mDcmTimerName=");
        sb.append(this.mDcmTimerName);
        sb.append(", mDcmTimerRunning=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mDcmTimerRunning, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
