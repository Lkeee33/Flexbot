package com.amazon.lastmile.mobile.network.connection.processor;

import com.amazon.lastmile.mobile.network.Connection;
import com.amazon.lastmile.mobile.network.stream.manager.StreamManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConnectionProcessor.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/connection/processor/ConnectionProcessor;", "", "streamManager", "Lcom/amazon/lastmile/mobile/network/stream/manager/StreamManager;", "getStreamManager", "()Lcom/amazon/lastmile/mobile/network/stream/manager/StreamManager;", "consumeConnection", "", "connection", "Lcom/amazon/lastmile/mobile/network/Connection;", "(Lcom/amazon/lastmile/mobile/network/Connection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processIncomingPackets", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ConnectionProcessor {
    void close();

    Object consumeConnection(Connection connection, Continuation<? super Unit> continuation);

    StreamManager getStreamManager();

    Object processIncomingPackets(Continuation<? super Unit> continuation);
}
