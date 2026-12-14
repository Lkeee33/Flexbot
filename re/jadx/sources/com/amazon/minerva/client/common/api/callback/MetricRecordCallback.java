package com.amazon.minerva.client.common.api.callback;

import com.amazon.minerva.client.common.api.MetricEvent;

/* JADX INFO: loaded from: classes26.dex */
public interface MetricRecordCallback {
    void onError(MetricRecordStatus metricRecordStatus, MetricEvent metricEvent);
}
