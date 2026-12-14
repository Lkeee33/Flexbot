package com.amazon.minerva.client.thirdparty.aggregation;

import com.amazon.minerva.client.thirdparty.metric.AggregatedLong;
import com.amazon.minerva.client.thirdparty.utils.CustomMath;
import java.util.Collections;

/* JADX INFO: loaded from: classes26.dex */
public class SimpleAvgAggregatedLongKeyValPair implements AggregatedLongKeyValPair {
    private long mSum = 0;
    private long mCount = 0;

    @Override // com.amazon.minerva.client.thirdparty.aggregation.AggregatedLongKeyValPair
    public void addValue(long j2) {
        this.mSum = CustomMath.addExact(this.mSum, j2);
        this.mCount++;
    }

    @Override // com.amazon.minerva.client.thirdparty.aggregation.AggregatedLongKeyValPair
    public AggregatedLong getAggregatedValue() {
        long j2 = this.mCount;
        if (j2 == 0) {
            return null;
        }
        return new AggregatedLong(Collections.singletonList(Long.valueOf(Math.round(this.mSum / j2))), Collections.singletonList(Long.valueOf(this.mCount)));
    }
}
