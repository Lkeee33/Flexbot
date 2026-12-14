package com.amazon.flex.scheduling.network.caching.strategy;

import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: NetworkCacheStrategy.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\n\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/strategy/NetworkCacheStrategy;", "", "shouldStoreInCache", "", "getShouldStoreInCache", "()Z", "isValid", "pair", "Lkotlin/Pair;", "", "actionTime", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkCacheStrategy {
    boolean getShouldStoreInCache();

    boolean isValid(Pair<Long, ? extends Object> pair, long actionTime);
}
