package com.jayway.jsonpath.internal.function.numeric;

/* JADX INFO: loaded from: classes16.dex */
public class Min extends AbstractAggregation {
    public Double min = Double.valueOf(Double.MAX_VALUE);

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final Double getValue() {
        return this.min;
    }

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final void next(Number number) {
        if (this.min.doubleValue() > number.doubleValue()) {
            this.min = Double.valueOf(number.doubleValue());
        }
    }
}
