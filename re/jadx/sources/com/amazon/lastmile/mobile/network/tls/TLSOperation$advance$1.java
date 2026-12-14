package com.amazon.lastmile.mobile.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TLSOperation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.lastmile.mobile.network.tls.TLSOperation", f = "TLSOperation.kt", i = {}, l = {57, 86, 110}, m = "advance$public_release", n = {}, s = {}, v = 1)
public final class TLSOperation$advance$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TLSOperation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TLSOperation$advance$1(TLSOperation tLSOperation, Continuation<? super TLSOperation$advance$1> continuation) {
        super(continuation);
        this.this$0 = tLSOperation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.advance$public_release(this);
    }
}
