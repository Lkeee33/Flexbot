package com.amazon.minerva.client.thirdparty.aggregation;

import com.amazon.minerva.client.thirdparty.metric.AggregatedDouble;
import java.util.Collections;

/* JADX INFO: loaded from: classes26.dex */
public class SimpleSumAggregatedDoubleKeyValPair implements AggregatedDoubleKeyValPair {
    private double mSum = 0.0d;

    @Override // com.amazon.minerva.client.thirdparty.aggregation.AggregatedDoubleKeyValPair
    public void addValue(double d2) {
        double d3 = this.mSum + d2;
        if (Double.isInfinite(d3) || Double.isNaN(d3)) {
            throw new ArithmeticException("Value added would overflow Double, dropped");
        }
        this.mSum = d3;
    }

    @Override // com.amazon.minerva.client.thirdparty.aggregation.AggregatedDoubleKeyValPair
    public AggregatedDouble getAggregatedValue() {
        double d2 = this.mSum;
        if (d2 == 0.0d) {
            return null;
        }
        return new AggregatedDouble(Collections.singletonList(Double.valueOf(d2)), Collections.singletonList(Double.valueOf(1.0d)));
    }
}
