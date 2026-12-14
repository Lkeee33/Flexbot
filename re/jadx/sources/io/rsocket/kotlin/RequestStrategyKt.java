package io.rsocket.kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestStrategy.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RequestStrategyKt {
    private static final RequestStrategy DefaultStrategy = new PrefetchStrategy();

    private static /* synthetic */ void getDefaultStrategy$annotations() {
    }

    public static final RequestStrategy.Element requestStrategy(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        RequestStrategy requestStrategy = (RequestStrategy) coroutineContext.get(RequestStrategy.Key);
        if (requestStrategy == null) {
            requestStrategy = DefaultStrategy;
        }
        return requestStrategy.provide();
    }
}
