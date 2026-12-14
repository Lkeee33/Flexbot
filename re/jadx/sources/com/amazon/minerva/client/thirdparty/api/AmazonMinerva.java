package com.amazon.minerva.client.thirdparty.api;

/* JADX INFO: loaded from: classes26.dex */
public interface AmazonMinerva {
    void flush();

    void record(MetricEvent metricEvent);

    void shutdown();

    @Deprecated
    void shutdownWithUpload();
}
