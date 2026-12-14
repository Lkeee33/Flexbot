package com.amazon.rabbit.android.cache;

import androidx.annotation.WorkerThread;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AdaptiveGuardrailsCacheUtilsApi.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0006H'J\u000e\u0010\n\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/cache/AdaptiveGuardrailsCacheUtilsApi;", "", "getConsecutiveOfflineDeliveries", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setConsecutiveOfflineDeliveries", "", "count", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConsecutiveOfflineDeliveriesSync", "getMinutesSinceLastOfflineNudge", "setGoOnlineModalDismissedTimestamp", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdaptiveGuardrailsCacheUtilsApi {
    @WorkerThread
    Object getConsecutiveOfflineDeliveries(Continuation<? super Integer> continuation);

    @WorkerThread
    Object getMinutesSinceLastOfflineNudge(Continuation<? super Integer> continuation);

    @WorkerThread
    Object setConsecutiveOfflineDeliveries(int i2, Continuation<? super Unit> continuation);

    @WorkerThread
    Object setGoOnlineModalDismissedTimestamp(Continuation<? super Unit> continuation);

    @WorkerThread
    void updateConsecutiveOfflineDeliveriesSync();
}
