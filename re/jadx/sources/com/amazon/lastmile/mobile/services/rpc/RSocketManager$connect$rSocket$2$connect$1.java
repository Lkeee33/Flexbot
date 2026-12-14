package com.amazon.lastmile.mobile.services.rpc;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RSocketManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.lastmile.mobile.services.rpc.RSocketManager$connect$rSocket$2", f = "RSocketManager.kt", i = {}, l = {133}, m = "connect", n = {}, s = {}, v = 1)
public final class RSocketManager$connect$rSocket$2$connect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RSocketManager$connect$rSocket$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RSocketManager$connect$rSocket$2$connect$1(RSocketManager$connect$rSocket$2 rSocketManager$connect$rSocket$2, Continuation<? super RSocketManager$connect$rSocket$2$connect$1> continuation) {
        super(continuation);
        this.this$0 = rSocketManager$connect$rSocket$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connect(this);
    }
}
