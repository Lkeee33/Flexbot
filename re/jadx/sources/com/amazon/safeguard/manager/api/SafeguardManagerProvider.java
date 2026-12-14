package com.amazon.safeguard.manager.api;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SafeguardManagerProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u000e\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/manager/api/SafeguardManagerProvider;", "", "setup", "", "showAtStopSummary", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onApproachingDestination", "safeguard-manager-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafeguardManagerProvider {

    /* JADX INFO: compiled from: SafeguardManagerProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object onApproachingDestination(SafeguardManagerProvider safeguardManagerProvider, Continuation<? super Unit> continuation) {
            return SafeguardManagerProvider.super.onApproachingDestination(continuation);
        }

        @Deprecated
        public static void setup(SafeguardManagerProvider safeguardManagerProvider) {
            SafeguardManagerProvider.super.setup();
        }

        @Deprecated
        public static Object showAtStopSummary(SafeguardManagerProvider safeguardManagerProvider, Continuation<? super Unit> continuation) {
            return SafeguardManagerProvider.super.showAtStopSummary(continuation);
        }
    }

    static /* synthetic */ Object onApproachingDestination$suspendImpl(SafeguardManagerProvider safeguardManagerProvider, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object showAtStopSummary$suspendImpl(SafeguardManagerProvider safeguardManagerProvider, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object onApproachingDestination(Continuation<? super Unit> continuation) {
        return onApproachingDestination$suspendImpl(this, continuation);
    }

    default void setup() {
    }

    default Object showAtStopSummary(Continuation<? super Unit> continuation) {
        return showAtStopSummary$suspendImpl(this, continuation);
    }
}
