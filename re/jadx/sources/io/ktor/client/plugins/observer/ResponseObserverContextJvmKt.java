package io.ktor.client.plugins.observer;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.slf4j.MDCContext;

/* JADX INFO: compiled from: ResponseObserverContextJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ResponseObserverContextJvmKt {
    public static final Object getResponseObserverContext(Continuation<? super CoroutineContext> continuation) {
        MDCContext mDCContext = (MDCContext) continuation.getContext().get(MDCContext.INSTANCE);
        return mDCContext != null ? mDCContext : EmptyCoroutineContext.INSTANCE;
    }
}
