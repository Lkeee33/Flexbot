package com.amazon.rabbit.android.log.metrics;

import com.amazon.client.metrics.thirdparty.DataPoint;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.client.metrics.thirdparty.MetricEventType;
import com.amazon.client.metrics.thirdparty.MetricsException;
import com.amazon.rabbit.profiler.Profiler;
import com.amazon.rabbit.profiler.TraceKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpVersion;

/* JADX INFO: loaded from: classes28.dex */
public class RabbitMetricEvent implements MetricEvent {
    private final MetricEvent mMetricEvent;
    private Map<String, TraceKey> mProfilerTraces = Collections.synchronizedMap(new HashMap());

    public RabbitMetricEvent(MetricEvent metricEvent) {
        this.mMetricEvent = metricEvent;
    }

    private void discardProfilerTrace(String str) {
        Profiler.discardTrace(this.mProfilerTraces.remove(str));
    }

    private void endProfilerTrace(String str) {
        this.mProfilerTraces.remove(str);
    }

    private String getProfilerPrefix() {
        String source = getSource();
        if (source.contains("_Db_")) {
            return "SERIALIZE";
        }
        if (source.contains("_Gateway_")) {
            return HttpVersion.HTTP;
        }
        return source.contains("Sync") ? "SYNC" : "METRIC";
    }

    private boolean isNetworkingMetric() {
        String source = getSource();
        return source.contains("Sync") || source.contains("_Gateway_");
    }

    private void startProfilerTrace(String str) {
        this.mProfilerTraces.put(str, isNetworkingMetric() ? Profiler.beginDataTrace("%s:%s/%s", getProfilerPrefix(), getSource(), str) : Profiler.beginTrace("%s:%s/%s", getProfilerPrefix(), getSource(), str));
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addCounter(String str, double d2) {
        this.mMetricEvent.addCounter(str, d2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addDataPoint(DataPoint dataPoint) throws MetricsException {
        this.mMetricEvent.addDataPoint(dataPoint);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addDataPoints(List<DataPoint> list) throws MetricsException {
        this.mMetricEvent.addDataPoints(list);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addString(String str, String str2) {
        this.mMetricEvent.addString(str, str2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addTimer(String str, double d2) {
        this.mMetricEvent.addTimer(str, d2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addTimer(String str, double d2, int i2) {
        this.mMetricEvent.addTimer(str, d2, i2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void appendString(String str, String str2) {
        this.mMetricEvent.appendString(str, str2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void clear() {
        this.mMetricEvent.clear();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public boolean getAnonymous() {
        return this.mMetricEvent.getAnonymous();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public List<DataPoint> getAsDataPoints() {
        return this.mMetricEvent.getAsDataPoints();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public MetricEventType getMetricEventType() {
        return this.mMetricEvent.getMetricEventType();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getNonAnonymousCustomerId() {
        return this.mMetricEvent.getNonAnonymousCustomerId();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getNonAnonymousSessionId() {
        return this.mMetricEvent.getNonAnonymousSessionId();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getProgram() {
        return this.mMetricEvent.getProgram();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getSource() {
        return this.mMetricEvent.getSource();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    @Deprecated
    public boolean hasDataPoints() {
        return this.mMetricEvent.hasDataPoints();
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void incrementCounter(String str, double d2) {
        this.mMetricEvent.incrementCounter(str, d2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeCounter(String str) {
        this.mMetricEvent.removeCounter(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeString(String str) {
        this.mMetricEvent.removeString(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeTimer(String str) {
        this.mMetricEvent.removeTimer(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void restoreFromMap(Map<String, String> map) throws IllegalArgumentException {
        this.mMetricEvent.restoreFromMap(map);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void saveToMap(Map<String, String> map) {
        this.mMetricEvent.saveToMap(map);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setAnonymous(boolean z2) {
        this.mMetricEvent.setAnonymous(z2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setClickstreamUserAgent(String str) {
        this.mMetricEvent.setClickstreamUserAgent(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setNonAnonymousCustomerId(String str) {
        this.mMetricEvent.setNonAnonymousCustomerId(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setNonAnonymousSessionId(String str) {
        this.mMetricEvent.setNonAnonymousSessionId(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void startTimer(String str) {
        this.mMetricEvent.startTimer(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void stopTimer(String str) {
        this.mMetricEvent.stopTimer(str);
    }
}
