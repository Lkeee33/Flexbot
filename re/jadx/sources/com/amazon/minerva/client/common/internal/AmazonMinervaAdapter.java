package com.amazon.minerva.client.common.internal;

import com.amazon.minerva.client.common.api.MetricEvent;

/* JADX INFO: loaded from: classes26.dex */
public interface AmazonMinervaAdapter {
    void flush();

    void record(MetricEvent metricEvent);

    void shutdown();

    void shutdownWithUpload();
}
