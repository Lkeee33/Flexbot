package com.amazon.lastmile.mobile.network.tls;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLSOperation.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"grow", "Ljava/nio/ByteBuffer;", "capacity", "", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TLSOperationKt {
    public static final ByteBuffer grow(ByteBuffer byteBuffer, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        if (i2 > byteBuffer.capacity()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
            Intrinsics.checkNotNull(byteBufferAllocate);
            return byteBufferAllocate;
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(byteBuffer.capacity() * 2);
        Intrinsics.checkNotNull(byteBufferAllocate2);
        return byteBufferAllocate2;
    }
}
