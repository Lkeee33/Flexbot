package com.amazon.lastmile.mobile.network.io;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000e\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0010J&\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0017J\b\u0010\u001b\u001a\u00020\u001aH&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/io/Source;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "isClosedForRead", "", "()Z", "availableForRead", "", "getAvailableForRead", "()I", "totalBytesRead", "", "getTotalBytesRead", "()J", "readByte", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readInt", "readAvailable", "dst", "", TypedValues.CycleType.S_WAVE_OFFSET, Length.TOKEN_NAME, "([BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFully", "", "close", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Source extends AutoCloseable {
    void close();

    int getAvailableForRead();

    long getTotalBytesRead();

    boolean isClosedForRead();

    Object readAvailable(byte[] bArr, int i2, int i3, Continuation<? super Integer> continuation);

    Object readAvailable(byte[] bArr, Continuation<? super Integer> continuation);

    Object readByte(Continuation<? super Byte> continuation);

    Object readFully(byte[] bArr, int i2, int i3, Continuation<? super Unit> continuation);

    Object readInt(Continuation<? super Integer> continuation);
}
