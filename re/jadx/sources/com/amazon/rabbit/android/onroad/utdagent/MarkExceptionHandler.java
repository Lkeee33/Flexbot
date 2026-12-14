package com.amazon.rabbit.android.onroad.utdagent;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MarkExceptionHandler.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/MarkExceptionHandler;", "", "updateSubstopStatus", "Lkotlin/Result;", "", "substopId", "", "stopId", "reasonCode", "updateSubstopStatus-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MarkExceptionHandler {
    /* JADX INFO: renamed from: updateSubstopStatus-BWLJW6A, reason: not valid java name */
    Object mo16990updateSubstopStatusBWLJW6A(String str, String str2, String str3, Continuation<? super Result<Unit>> continuation) throws IllegalStateException;
}
