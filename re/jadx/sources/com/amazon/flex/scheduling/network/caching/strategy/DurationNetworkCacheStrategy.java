package com.amazon.flex.scheduling.network.caching.strategy;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DurationNetworkCacheStrategy.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\f\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/strategy/DurationNetworkCacheStrategy;", "Lcom/amazon/flex/scheduling/network/caching/strategy/NetworkCacheStrategy;", "cacheRate", "Lcom/amazon/flex/scheduling/network/caching/strategy/DurationNetworkCacheStrategy$Companion$CacheRates;", "shouldStoreInCache", "", "<init>", "(Lcom/amazon/flex/scheduling/network/caching/strategy/DurationNetworkCacheStrategy$Companion$CacheRates;Z)V", "getCacheRate", "()Lcom/amazon/flex/scheduling/network/caching/strategy/DurationNetworkCacheStrategy$Companion$CacheRates;", "getShouldStoreInCache", "()Z", "isValid", "pair", "Lkotlin/Pair;", "", "", "actionTime", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DurationNetworkCacheStrategy implements NetworkCacheStrategy {
    public static final int $stable = 0;
    private final Companion.CacheRates cacheRate;
    private final boolean shouldStoreInCache;

    /* JADX WARN: Multi-variable type inference failed */
    public DurationNetworkCacheStrategy() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public DurationNetworkCacheStrategy(Companion.CacheRates cacheRate, boolean z2) {
        Intrinsics.checkNotNullParameter(cacheRate, "cacheRate");
        this.cacheRate = cacheRate;
        this.shouldStoreInCache = z2;
    }

    public /* synthetic */ DurationNetworkCacheStrategy(Companion.CacheRates cacheRates, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Companion.CacheRates.SHORT : cacheRates, (i2 & 2) != 0 ? true : z2);
    }

    public final Companion.CacheRates getCacheRate() {
        return this.cacheRate;
    }

    @Override // com.amazon.flex.scheduling.network.caching.strategy.NetworkCacheStrategy
    public boolean getShouldStoreInCache() {
        return this.shouldStoreInCache;
    }

    @Override // com.amazon.flex.scheduling.network.caching.strategy.NetworkCacheStrategy
    public boolean isValid(Pair<Long, ? extends Object> pair, long actionTime) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return actionTime < this.cacheRate.getDuration() + pair.first.longValue();
    }
}
