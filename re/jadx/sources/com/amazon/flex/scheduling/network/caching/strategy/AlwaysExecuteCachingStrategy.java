package com.amazon.flex.scheduling.network.caching.strategy;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlwaysExecuteCachingStrategy.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/strategy/AlwaysExecuteCachingStrategy;", "Lcom/amazon/flex/scheduling/network/caching/strategy/NetworkCacheStrategy;", "shouldStoreInCache", "", "<init>", "(Z)V", "getShouldStoreInCache", "()Z", "isValid", "pair", "Lkotlin/Pair;", "", "", "actionTime", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AlwaysExecuteCachingStrategy implements NetworkCacheStrategy {
    public static final int $stable = 0;
    private final boolean shouldStoreInCache;

    public AlwaysExecuteCachingStrategy(boolean z2) {
        this.shouldStoreInCache = z2;
    }

    @Override // com.amazon.flex.scheduling.network.caching.strategy.NetworkCacheStrategy
    public boolean getShouldStoreInCache() {
        return this.shouldStoreInCache;
    }

    @Override // com.amazon.flex.scheduling.network.caching.strategy.NetworkCacheStrategy
    public boolean isValid(Pair<Long, ? extends Object> pair, long actionTime) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return false;
    }
}
