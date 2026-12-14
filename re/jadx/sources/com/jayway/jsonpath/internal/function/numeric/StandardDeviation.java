package com.jayway.jsonpath.internal.function.numeric;

/* JADX INFO: loaded from: classes16.dex */
public class StandardDeviation extends AbstractAggregation {
    public Double count;
    public Double sum;
    public Double sumSq;

    public StandardDeviation() {
        Double dValueOf = Double.valueOf(0.0d);
        this.sumSq = dValueOf;
        this.sum = dValueOf;
        this.count = dValueOf;
    }

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final Double getValue() {
        return Double.valueOf(Math.sqrt((this.sumSq.doubleValue() / this.count.doubleValue()) - (((this.sum.doubleValue() * this.sum.doubleValue()) / this.count.doubleValue()) / this.count.doubleValue())));
    }

    @Override // com.jayway.jsonpath.internal.function.numeric.AbstractAggregation
    public final void next(Number number) {
        this.sum = Double.valueOf(number.doubleValue() + this.sum.doubleValue());
        this.sumSq = Double.valueOf((number.doubleValue() * number.doubleValue()) + this.sumSq.doubleValue());
        this.count = Double.valueOf(this.count.doubleValue() + 1.0d);
    }
}
