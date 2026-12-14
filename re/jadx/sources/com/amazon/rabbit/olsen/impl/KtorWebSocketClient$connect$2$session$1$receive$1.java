package com.amazon.rabbit.olsen.impl;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: KtorWebSocketClient.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1", f = "KtorWebSocketClient.kt", i = {}, l = {35}, m = "receive", n = {}, nl = {36}, s = {}, v = 2)
public final class KtorWebSocketClient$connect$2$session$1$receive$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KtorWebSocketClient$connect$2$session$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtorWebSocketClient$connect$2$session$1$receive$1(KtorWebSocketClient$connect$2$session$1 ktorWebSocketClient$connect$2$session$1, Continuation<? super KtorWebSocketClient$connect$2$session$1$receive$1> continuation) {
        super(continuation);
        this.this$0 = ktorWebSocketClient$connect$2$session$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.receive(this);
    }
}
