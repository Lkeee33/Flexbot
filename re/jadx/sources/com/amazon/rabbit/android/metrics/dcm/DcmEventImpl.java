package com.amazon.rabbit.android.metrics.dcm;

import com.amazon.client.metrics.thirdparty.MetricEvent;

/* JADX INFO: loaded from: classes28.dex */
public class DcmEventImpl implements IDcmEvent {
    private final MetricEvent metricEvent;

    public DcmEventImpl(MetricEvent metricEvent) {
        this.metricEvent = metricEvent;
    }

    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmEvent
    public void clear() {
        this.metricEvent.clear();
    }

    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmEvent
    public String getSource() {
        return this.metricEvent.getSource();
    }

    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmEvent
    public void incrementCounter(String str, double d2) {
        this.metricEvent.incrementCounter(str, d2);
    }

    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmEvent
    public void startTimer(String str) {
        this.metricEvent.startTimer(str);
    }

    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmEvent
    public void stopTimer(String str) {
        this.metricEvent.stopTimer(str);
    }
}
