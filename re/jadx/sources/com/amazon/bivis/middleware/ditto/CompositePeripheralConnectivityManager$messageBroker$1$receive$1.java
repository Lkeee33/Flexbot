package com.amazon.bivis.middleware.ditto;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CompositePeripheralConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.bivis.middleware.ditto.CompositePeripheralConnectivityManager$messageBroker$1", f = "CompositePeripheralConnectivityManager.kt", i = {}, l = {101, 102, 103}, m = "receive", n = {}, nl = {102, 101, -1}, s = {}, v = 2)
public final class CompositePeripheralConnectivityManager$messageBroker$1$receive$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CompositePeripheralConnectivityManager$messageBroker$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositePeripheralConnectivityManager$messageBroker$1$receive$1(CompositePeripheralConnectivityManager$messageBroker$1 compositePeripheralConnectivityManager$messageBroker$1, Continuation<? super CompositePeripheralConnectivityManager$messageBroker$1$receive$1> continuation) {
        super(continuation);
        this.this$0 = compositePeripheralConnectivityManager$messageBroker$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.receive(this);
    }
}
