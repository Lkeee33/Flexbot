package com.amazon.rabbitjjandroid.interfaces.handoff;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HandoffIntentHandler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentHandler;", "", "handleIntent", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome;", "intent", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentContract;", "(Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidContext", "", "stopId", "", "substopId", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffIntentHandler {
    Object handleIntent(HandoffIntentContract handoffIntentContract, Continuation<? super HandoffIntentOutcome> continuation);

    boolean isValidContext(String stopId, String substopId);
}
