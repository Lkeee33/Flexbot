package com.amazon.rabbit.android.accessinformation.api.oneclickexit;

import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AccessOneClickExitRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\fH¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitRepository;", "", "areAnyAccessPointsOneClickExit", "", "substopsIds", "", "", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTimerIfShould", "", "primaryStopId", "getTrIdsWithActiveOneClickExitTimers", "Lkotlin/Result;", "getTrIdsWithActiveOneClickExitTimers-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessOneClickExitRepository {
    Object areAnyAccessPointsOneClickExit(Set<String> set, Continuation<? super Boolean> continuation);

    /* JADX INFO: renamed from: getTrIdsWithActiveOneClickExitTimers-IoAF18A, reason: not valid java name */
    Object mo16017getTrIdsWithActiveOneClickExitTimersIoAF18A(Continuation<? super Result<? extends Set<String>>> continuation);

    void startTimerIfShould(String primaryStopId, Set<String> substopsIds);
}
