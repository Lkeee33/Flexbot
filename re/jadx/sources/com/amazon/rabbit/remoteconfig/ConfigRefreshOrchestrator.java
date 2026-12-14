package com.amazon.rabbit.remoteconfig;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConfigRefreshOrchestrator.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/ConfigRefreshOrchestrator;", "", "onPollTick", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onContextChanged", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConfigRefreshOrchestrator {
    Object onContextChanged(Continuation<? super Unit> continuation);

    Object onPollTick(Continuation<? super Unit> continuation);
}
