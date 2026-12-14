package com.amazon.rabbit.android.data.cache;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LocalCache;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class StopCache extends BaseCache<String, Stop> {
    @Inject
    public StopCache() {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.getClass();
        cacheBuilderNewBuilder.setValueStrength(LocalCache.Strength.SOFT);
        cacheBuilderNewBuilder.maximumSize(500L);
        this.mCache = cacheBuilderNewBuilder.build();
    }
}
