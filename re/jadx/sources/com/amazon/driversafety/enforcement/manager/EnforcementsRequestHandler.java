package com.amazon.driversafety.enforcement.manager;

import com.amazon.driversafety.enforcement.service.ExternalEnforcementsResponse;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EnforcementManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/manager/EnforcementsRequestHandler;", "", "lastRequestCompletedTimestamp", "", "getLastRequestCompletedTimestamp", "()J", "setLastRequestCompletedTimestamp", "(J)V", "requestExternalEnforcements", "Lcom/amazon/driversafety/enforcement/service/ExternalEnforcementsResponse;", Extras.INSTANT_OFFER_START_TIME, "endTime", "isCacheRequest", "", "(JJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLastRequestMadeTimestamp", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementsRequestHandler {
    long getLastRequestCompletedTimestamp();

    Object requestExternalEnforcements(long j2, long j3, boolean z2, Continuation<? super ExternalEnforcementsResponse> continuation);

    void setLastRequestCompletedTimestamp(long j2);

    void setLastRequestMadeTimestamp();
}
