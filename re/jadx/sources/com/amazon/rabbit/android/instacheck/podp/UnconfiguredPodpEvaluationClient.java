package com.amazon.rabbit.android.instacheck.podp;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UnconfiguredPodpEvaluationClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/UnconfiguredPodpEvaluationClient;", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationClient;", "<init>", "()V", "evaluate", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse;", "request", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationRequest;", "(Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnconfiguredPodpEvaluationClient implements PodpEvaluationClient {
    @Inject
    public UnconfiguredPodpEvaluationClient() {
    }

    @Override // com.amazon.rabbit.android.instacheck.podp.PodpEvaluationClient
    public Object evaluate(PodpEvaluationRequest podpEvaluationRequest, Continuation<? super PodpEvaluationResponse> continuation) {
        return new PodpEvaluationResponse.FailedOpen(PodpFailOpenReason.NO_CLIENT);
    }
}
