package com.amazon.transportstops.business;

import com.amazon.transportstops.model.ExceptionState;

/* JADX INFO: loaded from: classes18.dex */
public class ExecutionExceptionAggregationContext {
    boolean seenRejected = false;
    boolean seenUnactionable = false;
    boolean seenNone = false;
    boolean seenPartial = false;

    public void add(ExecutionExceptionAggregationContext executionExceptionAggregationContext) {
        if (executionExceptionAggregationContext.seenNone) {
            this.seenNone = true;
        }
        if (executionExceptionAggregationContext.seenRejected) {
            this.seenRejected = true;
        }
        if (executionExceptionAggregationContext.seenUnactionable) {
            this.seenUnactionable = true;
        }
        if (executionExceptionAggregationContext.seenPartial) {
            this.seenPartial = true;
        }
    }

    public void add(String str) {
        str.getClass();
        switch (str) {
            case "NONE":
                this.seenNone = true;
                return;
            case "REJECTED":
                this.seenRejected = true;
                return;
            case "PARTIALLY_DELIVERED":
                this.seenPartial = true;
                return;
            case "UNACTIONABLE":
                this.seenUnactionable = true;
                return;
            default:
                throw new IllegalArgumentException("Bad ExecutionExceptionState.");
        }
    }

    public String getExecutionException() {
        boolean z2 = this.seenRejected;
        if (!z2 && !this.seenUnactionable && !this.seenNone && !this.seenPartial) {
            throw new IllegalArgumentException("Bad ExecutionExceptionState.");
        }
        if (this.seenPartial) {
            return "PARTIALLY_DELIVERED";
        }
        boolean z3 = this.seenNone;
        if (z3 && (z2 || this.seenUnactionable)) {
            return "PARTIALLY_DELIVERED";
        }
        if (z2 || this.seenUnactionable || !z3) {
            return (z2 || !this.seenUnactionable || z3) ? "REJECTED" : ExceptionState.UNACTIONABLE;
        }
        return "NONE";
    }
}
