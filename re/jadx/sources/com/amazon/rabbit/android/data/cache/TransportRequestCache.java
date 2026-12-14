package com.amazon.rabbit.android.data.cache;

import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LocalCache;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class TransportRequestCache extends BaseCache<String, TransportRequest> {
    @Inject
    public TransportRequestCache() {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.getClass();
        cacheBuilderNewBuilder.setValueStrength(LocalCache.Strength.SOFT);
        cacheBuilderNewBuilder.maximumSize(500L);
        this.mCache = cacheBuilderNewBuilder.build();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void storeTransportRequest(TransportRequest transportRequest) {
        ((LocalCache.LocalManualCache) this.mCache).localCache.put((K) transportRequest.getTransportRequestId(), (V) transportRequest);
    }
}
