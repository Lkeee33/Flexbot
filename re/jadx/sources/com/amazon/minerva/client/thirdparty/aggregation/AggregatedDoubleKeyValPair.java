package com.amazon.minerva.client.thirdparty.aggregation;

import com.amazon.minerva.client.thirdparty.metric.AggregatedDouble;

/* JADX INFO: loaded from: classes26.dex */
public interface AggregatedDoubleKeyValPair {
    void addValue(double d2);

    AggregatedDouble getAggregatedValue();
}
