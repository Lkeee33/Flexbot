package com.amazon.lastmile.mobile.network.crypto.handshake;

import com.amazon.lastmile.mobile.network.io.Sink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: VariableLengthIntEncoder.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class HandshakeKt$writeSignMessage$$inlined$writeVarInt$1 extends FunctionReferenceImpl implements Function2<Byte, Continuation<? super Unit>, Object> {
    public HandshakeKt$writeSignMessage$$inlined$writeVarInt$1(Object obj) {
        super(2, obj, Sink.class, "writeByte", "writeByte(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(byte b2, Continuation<? super Unit> continuation) {
        return ((Sink) this.receiver).writeByte(b2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Byte b2, Continuation<? super Unit> continuation) {
        return invoke(b2.byteValue(), continuation);
    }
}
