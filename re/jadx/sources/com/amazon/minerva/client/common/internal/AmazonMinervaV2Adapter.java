package com.amazon.minerva.client.common.internal;

import com.amazon.minerva.client.common.api.MetricEvent;
import com.amazon.minerva.client.common.api.callback.MetricRecordCallback;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes26.dex */
public interface AmazonMinervaV2Adapter extends AmazonMinervaAdapter {
    void record(MetricEvent metricEvent, MetricRecordCallback metricRecordCallback);

    Future<Void> upload();
}
