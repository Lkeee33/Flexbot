package com.amazon.lastmile.mobile.services.rpc;

import io.rsocket.kotlin.Connection;
import io.rsocket.kotlin.transport.ClientTransport;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* JADX INFO: compiled from: RSocketManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class RSocketManager$connect$rSocket$2 implements ClientTransport {
    final /* synthetic */ CoroutineContext $connectionContext;
    final /* synthetic */ UUID $endpointIdentifier;
    final /* synthetic */ RSocketManager this$0;

    public RSocketManager$connect$rSocket$2(CoroutineContext coroutineContext, RSocketManager rSocketManager, UUID uuid) {
        this.$connectionContext = coroutineContext;
        this.this$0 = rSocketManager;
        this.$endpointIdentifier = uuid;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.rsocket.kotlin.transport.ClientTransport
    public final Object connect(Continuation<? super Connection> continuation) {
        RSocketManager$connect$rSocket$2$connect$1 rSocketManager$connect$rSocket$2$connect$1;
        CoroutineContext coroutineContext;
        if (continuation instanceof RSocketManager$connect$rSocket$2$connect$1) {
            rSocketManager$connect$rSocket$2$connect$1 = (RSocketManager$connect$rSocket$2$connect$1) continuation;
            int i2 = rSocketManager$connect$rSocket$2$connect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rSocketManager$connect$rSocket$2$connect$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rSocketManager$connect$rSocket$2$connect$1 = new RSocketManager$connect$rSocket$2$connect$1(this, continuation);
            }
        } else {
            rSocketManager$connect$rSocket$2$connect$1 = new RSocketManager$connect$rSocket$2$connect$1(this, continuation);
        }
        Object obj = rSocketManager$connect$rSocket$2$connect$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = rSocketManager$connect$rSocket$2$connect$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContext2 = this.$connectionContext;
            RpcTransport rpcTransport = this.this$0.transport;
            UUID uuid = this.$endpointIdentifier;
            rSocketManager$connect$rSocket$2$connect$1.L$0 = coroutineContext2;
            rSocketManager$connect$rSocket$2$connect$1.label = 1;
            Object objConnect = rpcTransport.connect(uuid, rSocketManager$connect$rSocket$2$connect$1);
            if (objConnect == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objConnect;
            coroutineContext = coroutineContext2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineContext = (CoroutineContext) rSocketManager$connect$rSocket$2$connect$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new RSocketConnection(coroutineContext, (RpcConnection) obj);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public /* bridge */ CoroutineContext getCoroutineContext() {
        return ClientTransport.DefaultImpls.getCoroutineContext(this);
    }
}
