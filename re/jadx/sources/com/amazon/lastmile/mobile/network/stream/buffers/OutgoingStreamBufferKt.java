package com.amazon.lastmile.mobile.network.stream.buffers;

import com.amazon.lastmile.mobile.network.configurations.NetworkConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutgoingStreamBuffer.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"actualAvailableToWrite", "", "Lcom/amazon/lastmile/mobile/network/stream/buffers/OutgoingStreamBuffer;", "getActualAvailableToWrite", "(Lcom/amazon/lastmile/mobile/network/stream/buffers/OutgoingStreamBuffer;)I", "actualAvailableToRead", "getActualAvailableToRead", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OutgoingStreamBufferKt {
    public static final int getActualAvailableToRead(OutgoingStreamBuffer outgoingStreamBuffer) {
        Intrinsics.checkNotNullParameter(outgoingStreamBuffer, "<this>");
        return (int) (outgoingStreamBuffer.getTotalBytesWritten() - outgoingStreamBuffer.getTotalBytesRead());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getActualAvailableToWrite(OutgoingStreamBuffer outgoingStreamBuffer) {
        return (outgoingStreamBuffer.getAvailableForWrite() == 0 && outgoingStreamBuffer.getAvailableForRead() == 0) ? NetworkConfiguration.STREAM_BUFFER_SIZE : outgoingStreamBuffer.getAvailableForWrite();
    }
}
