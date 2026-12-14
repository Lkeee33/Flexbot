package com.amazon.lastmile.mobile.network.stream.manager;

import com.amazon.lastmile.mobile.network.Protocol;
import com.amazon.lastmile.mobile.network.Stream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: StreamManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/manager/StreamManager;", "", "incomingStreams", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/Stream;", "getIncomingStreams", "()Lkotlinx/coroutines/flow/Flow;", "createOutgoingStream", "protocol", "Lcom/amazon/lastmile/mobile/network/Protocol;", "(Lcom/amazon/lastmile/mobile/network/Protocol;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createIncomingStream", "streamId", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "initialData", "", "createIncomingStream-16P4KV0", "(I[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCryptoStream", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStream", "getStream-vvzx6Xs", "(I)Lcom/amazon/lastmile/mobile/network/Stream;", "close", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface StreamManager {
    void close();

    Object createCryptoStream(Continuation<? super Stream> continuation);

    /* JADX INFO: renamed from: createIncomingStream-16P4KV0, reason: not valid java name */
    Object mo13556createIncomingStream16P4KV0(int i2, byte[] bArr, Continuation<? super Stream> continuation);

    Object createOutgoingStream(Protocol protocol, Continuation<? super Stream> continuation);

    Flow<Stream> getIncomingStreams();

    /* JADX INFO: renamed from: getStream-vvzx6Xs, reason: not valid java name */
    Stream mo13557getStreamvvzx6Xs(int streamId);
}
