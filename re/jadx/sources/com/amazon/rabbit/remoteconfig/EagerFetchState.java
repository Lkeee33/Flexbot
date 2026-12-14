package com.amazon.rabbit.remoteconfig;

import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: EagerFetchState.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/EagerFetchState;", "", "hasCompletedSuccessfully", "", "getHasCompletedSuccessfully", "()Z", AttestationMetricValue.FLOW_RESET, "", "markCompleted", "awaitCompletion", "timeout", "Lkotlin/time/Duration;", "awaitCompletion-VtjQ1oo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EagerFetchState {

    /* JADX INFO: compiled from: EagerFetchState.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: awaitCompletion-VtjQ1oo, reason: not valid java name */
        public static Object m19508awaitCompletionVtjQ1oo(EagerFetchState eagerFetchState, long j2, Continuation<? super Boolean> continuation) {
            return EagerFetchState.super.mo16329awaitCompletionVtjQ1oo(j2, continuation);
        }
    }

    /* JADX INFO: renamed from: awaitCompletion-VtjQ1oo$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m19507awaitCompletionVtjQ1oo$suspendImpl(EagerFetchState eagerFetchState, long j2, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: renamed from: awaitCompletion-VtjQ1oo */
    default Object mo16329awaitCompletionVtjQ1oo(long j2, Continuation<? super Boolean> continuation) {
        return m19507awaitCompletionVtjQ1oo$suspendImpl(this, j2, continuation);
    }

    boolean getHasCompletedSuccessfully();

    void markCompleted();

    void reset();
}
