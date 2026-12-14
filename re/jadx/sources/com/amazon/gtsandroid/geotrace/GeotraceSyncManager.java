package com.amazon.gtsandroid.geotrace;

import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;

/* JADX INFO: loaded from: classes24.dex */
public interface GeotraceSyncManager {
    void uploadGeoTraces(MetricEvent metricEvent) throws NetworkFailureException;
}
