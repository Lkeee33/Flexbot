package com.jayway.jsonpath.internal.function.numeric;

/* JADX INFO: loaded from: classes16.dex */
public class Max extends AbstractAggregation {
    public Double max = Double.valueOf(Double.MIN_VALUE);

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final Double getValue() {
        return this.max;
    }

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final void next(Number number) {
        if (this.max.doubleValue() < number.doubleValue()) {
            this.max = Double.valueOf(number.doubleValue());
        }
    }
}
