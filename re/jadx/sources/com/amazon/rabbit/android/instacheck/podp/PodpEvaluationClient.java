package com.amazon.rabbit.android.instacheck.podp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PodpEvaluationClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationClient;", "", "evaluate", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse;", "request", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationRequest;", "(Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PodpEvaluationClient {
    Object evaluate(PodpEvaluationRequest podpEvaluationRequest, Continuation<? super PodpEvaluationResponse> continuation);
}
