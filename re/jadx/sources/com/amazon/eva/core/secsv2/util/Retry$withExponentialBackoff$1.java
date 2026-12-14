package com.amazon.eva.core.secsv2.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Retry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.eva.core.secsv2.util.Retry", f = "Retry.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {26, 39}, m = "withExponentialBackoff-jecXKW4", n = {"action", "initialDelay", "maxDelay", "maxRetries", "multiplier", "jitterFactor", "attempt", "action", "initialDelay", "maxDelay", "maxRetries", "multiplier", "jitterFactor", "attempt", "stopRetries", "delay", "coercedDelay"}, nl = {28, 25}, s = {"L$0", "J$0", "J$1", "I$0", "D$0", "D$1", "I$1", "L$0", "J$0", "J$1", "I$0", "D$0", "D$1", "I$1", "Z$0", "J$2", "J$3"}, v = 2)
public final class Retry$withExponentialBackoff$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Retry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Retry$withExponentialBackoff$1(Retry retry, Continuation<? super Retry$withExponentialBackoff$1> continuation) {
        super(continuation);
        this.this$0 = retry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m11604withExponentialBackoffjecXKW4(0L, 0L, 0, 0.0d, 0.0d, null, this);
    }
}
