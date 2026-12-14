package com.amazon.minerva.client.thirdparty.aggregation;

import com.amazon.minerva.client.thirdparty.metric.AggregatedLong;

/* JADX INFO: loaded from: classes26.dex */
public interface AggregatedLongKeyValPair {
    void addValue(long j2);

    AggregatedLong getAggregatedValue();
}
