package io.rsocket.kotlin.internal;

import io.rsocket.kotlin.frame.Frame;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Prioritizer.kt */
/* JADX INFO: loaded from: classes20.dex */
@DebugMetadata(c = "io.rsocket.kotlin.internal.PrioritizerKt$selectFrame$1", f = "Prioritizer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PrioritizerKt$selectFrame$1 extends SuspendLambda implements Function2<Frame, Continuation<? super Frame>, Object> {
    public /* synthetic */ Object L$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PrioritizerKt$selectFrame$1 prioritizerKt$selectFrame$1 = new PrioritizerKt$selectFrame$1(2, continuation);
        prioritizerKt$selectFrame$1.L$0 = obj;
        return prioritizerKt$selectFrame$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Frame frame, Continuation<? super Frame> continuation) {
        return ((PrioritizerKt$selectFrame$1) create(frame, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return (Frame) this.L$0;
    }
}
