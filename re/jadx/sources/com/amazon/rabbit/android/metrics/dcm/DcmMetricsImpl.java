package com.amazon.rabbit.android.metrics.dcm;

import com.amazon.rabbit.android.log.metrics.Metrics;

/* JADX INFO: loaded from: classes28.dex */
public class DcmMetricsImpl implements IDcmMetrics {
    @Override // com.amazon.rabbit.android.metrics.dcm.IDcmMetrics
    public IDcmEvent createEvent(String str) {
        return new DcmEventImpl(Metrics.createEvent(str));
    }
}
