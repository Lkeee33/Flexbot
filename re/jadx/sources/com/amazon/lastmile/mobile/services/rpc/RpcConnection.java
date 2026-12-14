package com.amazon.lastmile.mobile.services.rpc;

import io.ktor.utils.io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RpcConnection.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/RpcConnection;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "receive", "Lio/ktor/utils/io/core/ByteReadPacket;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "", "data", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RpcConnection extends AutoCloseable {
    Object receive(Continuation<? super ByteReadPacket> continuation);

    Object send(ByteReadPacket byteReadPacket, Continuation<? super Unit> continuation);
}
