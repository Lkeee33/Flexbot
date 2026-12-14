package com.amazon.rabbit.android.raus;

import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RausClientImpl.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.rabbit.android.raus.RausClientImpl$consumeAssetUpdate$2$2$1", f = "RausClientImpl.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, nl = {125}, s = {}, v = 2)
public final class RausClientImpl$consumeAssetUpdate$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FileInputStream $assetStream;
    final /* synthetic */ Function2<InputStream, Continuation<? super Unit>, Object> $callback;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RausClientImpl$consumeAssetUpdate$2$2$1(Function2<? super InputStream, ? super Continuation<? super Unit>, ? extends Object> function2, FileInputStream fileInputStream, Continuation<? super RausClientImpl$consumeAssetUpdate$2$2$1> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$assetStream = fileInputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RausClientImpl$consumeAssetUpdate$2$2$1(this.$callback, this.$assetStream, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RausClientImpl$consumeAssetUpdate$2$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<InputStream, Continuation<? super Unit>, Object> function2 = this.$callback;
            FileInputStream fileInputStream = this.$assetStream;
            this.label = 1;
            if (function2.invoke(fileInputStream, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
