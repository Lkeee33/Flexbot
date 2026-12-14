package com.amazon.lastmile.mobile.network.stream.id;

import com.amazon.lastmile.mobile.network.Direction;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamIdGenerator.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/id/StreamIdGeneratorInternal;", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamIdGenerator;", "<init>", "()V", "endpointIdAndDirectionToStreamId", "", "Lcom/amazon/lastmile/mobile/network/stream/id/EndpointIdAndDirection;", "", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/atomicfu/locks/ReentrantLock;", "next", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "endpointIdAndDirection", "next-ax-CO7g", "(Lcom/amazon/lastmile/mobile/network/stream/id/EndpointIdAndDirection;)I", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamIdGeneratorInternal implements StreamIdGenerator {
    private final Map<EndpointIdAndDirection, Integer> endpointIdAndDirectionToStreamId = new LinkedHashMap();
    private final ReentrantLock lock = new ReentrantLock();

    @Override // com.amazon.lastmile.mobile.network.stream.id.StreamIdGenerator
    /* JADX INFO: renamed from: next-ax-CO7g */
    public int mo13554nextaxCO7g(EndpointIdAndDirection endpointIdAndDirection) {
        Intrinsics.checkNotNullParameter(endpointIdAndDirection, "endpointIdAndDirection");
        int i2 = endpointIdAndDirection.getDirection() == Direction.OUTGOING ? 8 : 9;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Map<EndpointIdAndDirection, Integer> map = this.endpointIdAndDirectionToStreamId;
            Integer numValueOf = map.get(endpointIdAndDirection);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(i2);
                map.put(endpointIdAndDirection, numValueOf);
            }
            int iIntValue = numValueOf.intValue() + 2;
            this.endpointIdAndDirectionToStreamId.put(endpointIdAndDirection, Integer.valueOf(iIntValue));
            return StreamId.m13547constructorimpl(iIntValue);
        } finally {
            reentrantLock.unlock();
        }
    }
}
