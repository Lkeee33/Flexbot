package com.amazon.lastmile.tedp.coroutine;

import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: TedpCoroutineScopeComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/tedp/coroutine/TedpCoroutineScopeComponent;", "", "providesCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/amazon/lastmile/tedp/coroutine/TedpCoroutineScope;", "ioCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TedpCoroutineScopeComponent {

    /* JADX INFO: compiled from: TedpCoroutineScopeComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static CoroutineScope providesCoroutineScope(TedpCoroutineScopeComponent tedpCoroutineScopeComponent, CoroutineDispatcher ioCoroutineDispatcher) {
            Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
            return TedpCoroutineScopeComponent.super.providesCoroutineScope(ioCoroutineDispatcher);
        }
    }

    default CoroutineScope providesCoroutineScope(CoroutineDispatcher ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        EmptyCoroutineContext.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "context");
        return CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.plus(new CoroutineName("TEDP")));
    }
}
