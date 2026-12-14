package com.amazon.flex.scheduling.network.caching.managers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShortDurationCacheManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/managers/ShortDurationCacheManager;", "", "flexSchedulingNetworkCacheManager", "Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;", "<init>", "(Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;)V", "getCachedValuesIfValid", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", "it", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShortDurationCacheManager {
    public static final int $stable = 8;
    private final FlexSchedulingNetworkCacheManager flexSchedulingNetworkCacheManager;

    public ShortDurationCacheManager(FlexSchedulingNetworkCacheManager flexSchedulingNetworkCacheManager) {
        Intrinsics.checkNotNullParameter(flexSchedulingNetworkCacheManager, "flexSchedulingNetworkCacheManager");
        this.flexSchedulingNetworkCacheManager = flexSchedulingNetworkCacheManager;
    }

    public final Object getCachedValuesIfValid(String str, Continuation<Object> continuation) {
        return this.flexSchedulingNetworkCacheManager.getCachedValuesIfValid(str, continuation);
    }

    public final Object store(Object obj, String str, Continuation<? super Unit> continuation) {
        Object objStore = this.flexSchedulingNetworkCacheManager.store(obj, str, continuation);
        return objStore == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStore : Unit.INSTANCE;
    }
}
