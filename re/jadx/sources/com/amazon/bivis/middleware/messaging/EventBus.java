package com.amazon.bivis.middleware.messaging;

import com.amazon.rabbit.android.messagebroker.GetUserDataMessageEmitterKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: EventBus.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/EventBus;", "EventType", "", "publish", "", "event", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", GetUserDataMessageEmitterKt.SUBSCRIBE, "Lkotlinx/coroutines/flow/SharedFlow;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventBus<EventType> {
    Object publish(EventType eventtype, Continuation<? super Unit> continuation);

    SharedFlow<EventType> subscribe();
}
