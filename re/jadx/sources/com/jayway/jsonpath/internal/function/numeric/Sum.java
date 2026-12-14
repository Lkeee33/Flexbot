package com.jayway.jsonpath.internal.function.numeric;

/* JADX INFO: loaded from: classes16.dex */
public class Sum extends AbstractAggregation {
    public Double summation = Double.valueOf(0.0d);

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final Double getValue() {
        return this.summation;
    }

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final void next(Number number) {
        this.summation = Double.valueOf(number.doubleValue() + this.summation.doubleValue());
    }
}
