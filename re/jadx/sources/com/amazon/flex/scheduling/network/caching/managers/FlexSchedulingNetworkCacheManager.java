package com.amazon.flex.scheduling.network.caching.managers;

import com.amazon.flex.scheduling.network.caching.NetworkCacheDataSource;
import com.amazon.flex.scheduling.network.caching.strategy.NetworkCacheStrategy;
import com.amazon.flex.scheduling.utils.FSKDateTimeProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FlexSchedulingNetworkCacheManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0015R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/network/caching/managers/FlexSchedulingNetworkCacheManager;", "", "dateTimeProvider", "Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider;", "getDateTimeProvider", "()Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider;", "networkCacheDataSource", "Lcom/amazon/flex/scheduling/network/caching/NetworkCacheDataSource;", "getNetworkCacheDataSource", "()Lcom/amazon/flex/scheduling/network/caching/NetworkCacheDataSource;", "networkCacheStrategy", "Lcom/amazon/flex/scheduling/network/caching/strategy/NetworkCacheStrategy;", "getNetworkCacheStrategy", "()Lcom/amazon/flex/scheduling/network/caching/strategy/NetworkCacheStrategy;", "getCachedValuesIfValid", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", "it", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FlexSchedulingNetworkCacheManager {
    Object getCachedValuesIfValid(String str, Continuation<Object> continuation);

    FSKDateTimeProvider getDateTimeProvider();

    NetworkCacheDataSource getNetworkCacheDataSource();

    NetworkCacheStrategy getNetworkCacheStrategy();

    Object store(Object obj, String str, Continuation<? super Unit> continuation);
}
