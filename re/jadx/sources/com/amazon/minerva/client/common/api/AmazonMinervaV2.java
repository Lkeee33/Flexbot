package com.amazon.minerva.client.common.api;

import com.amazon.minerva.client.common.api.callback.MetricRecordCallback;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes26.dex */
public interface AmazonMinervaV2 extends AmazonMinerva {
    void record(MetricEvent metricEvent, MetricRecordCallback metricRecordCallback);

    Future<Void> upload();
}
