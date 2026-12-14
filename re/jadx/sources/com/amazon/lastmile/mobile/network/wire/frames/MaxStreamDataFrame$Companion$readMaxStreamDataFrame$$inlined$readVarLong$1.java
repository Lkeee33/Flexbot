package com.amazon.lastmile.mobile.network.wire.frames;

import com.amazon.lastmile.mobile.network.io.Source;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: VariableLengthIntDecoder.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class MaxStreamDataFrame$Companion$readMaxStreamDataFrame$$inlined$readVarLong$1 extends FunctionReferenceImpl implements Function1<Continuation<? super Byte>, Object> {
    public MaxStreamDataFrame$Companion$readMaxStreamDataFrame$$inlined$readVarLong$1(Object obj) {
        super(1, obj, Source.class, "readByte", "readByte(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Byte> continuation) {
        return ((Source) this.receiver).readByte(continuation);
    }
}
