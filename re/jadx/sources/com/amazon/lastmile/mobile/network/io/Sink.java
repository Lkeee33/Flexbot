package com.amazon.lastmile.mobile.network.io;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.callercontext.ContextChain;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Sink.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u001dJ&\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\rH¦@¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\rH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/io/Sink;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "isClosedForWrite", "", "()Z", "availableForWrite", "", "getAvailableForWrite", "()I", "autoFlush", "getAutoFlush", "writeByte", "", "b", "", "(BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeInt", ContextChain.TAG_INFRA, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeLong", "value", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeAvailable", "src", "", TypedValues.CycleType.S_WAVE_OFFSET, Length.TOKEN_NAME, "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeFully", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Sink extends AutoCloseable {
    @Override // java.lang.AutoCloseable, com.amazon.lastmile.mobile.network.io.Source
    void close();

    Object flush(Continuation<? super Unit> continuation);

    boolean getAutoFlush();

    int getAvailableForWrite();

    boolean isClosedForWrite();

    Object writeAvailable(byte[] bArr, int i2, int i3, Continuation<? super Integer> continuation);

    Object writeByte(byte b2, Continuation<? super Unit> continuation);

    Object writeFully(byte[] bArr, int i2, int i3, Continuation<? super Unit> continuation);

    Object writeFully(byte[] bArr, Continuation<? super Unit> continuation);

    Object writeInt(int i2, Continuation<? super Unit> continuation);

    Object writeLong(long j2, Continuation<? super Unit> continuation);
}
