package com.amazon.bivis.middleware.messaging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: MessageBroker.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/MessageBroker;", "", "send", "", "message", "Lcom/amazon/bivis/middleware/messaging/BinaryMessage;", "(Lcom/amazon/bivis/middleware/messaging/BinaryMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "Lkotlinx/coroutines/flow/SharedFlow;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageBroker {
    Object receive(Continuation<? super SharedFlow<BinaryMessage>> continuation);

    Object send(BinaryMessage binaryMessage, Continuation<? super Unit> continuation);
}
