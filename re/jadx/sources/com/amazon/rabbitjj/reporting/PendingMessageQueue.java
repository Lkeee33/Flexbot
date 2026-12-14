package com.amazon.rabbitjj.reporting;

import com.amazon.rabbit.platform.messagebus.Message;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PendingMessageQueueImpl.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PendingMessageQueue;", "", "enqueueOrQueue", "", "message", "Lcom/amazon/rabbit/platform/messagebus/Message;", "(Lcom/amazon/rabbit/platform/messagebus/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueueSize", "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PendingMessageQueue {
    Object enqueueOrQueue(Message message, Continuation<? super Unit> continuation);

    int getQueueSize();
}
