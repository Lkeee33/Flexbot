package com.amazon.flex.scheduling.network.caching.managers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlwaysExecuteCacheManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/managers/AlwaysExecuteCacheManager;", "", "flexSchedulingNetworkCacheManager", "Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;", "<init>", "(Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;)V", "getFlexSchedulingNetworkCacheManager", "()Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;", "getCachedValuesIfValid", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", "it", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AlwaysExecuteCacheManager {
    public static final int $stable = 8;
    private final FlexSchedulingNetworkCacheManager flexSchedulingNetworkCacheManager;

    public AlwaysExecuteCacheManager(FlexSchedulingNetworkCacheManager flexSchedulingNetworkCacheManager) {
        Intrinsics.checkNotNullParameter(flexSchedulingNetworkCacheManager, "flexSchedulingNetworkCacheManager");
        this.flexSchedulingNetworkCacheManager = flexSchedulingNetworkCacheManager;
    }

    public final Object getCachedValuesIfValid(String str, Continuation<Object> continuation) {
        return this.flexSchedulingNetworkCacheManager.getCachedValuesIfValid(str, continuation);
    }

    public final FlexSchedulingNetworkCacheManager getFlexSchedulingNetworkCacheManager() {
        return this.flexSchedulingNetworkCacheManager;
    }

    public final Object store(Object obj, String str, Continuation<? super Unit> continuation) {
        Object objStore = this.flexSchedulingNetworkCacheManager.store(obj, str, continuation);
        return objStore == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStore : Unit.INSTANCE;
    }
}
