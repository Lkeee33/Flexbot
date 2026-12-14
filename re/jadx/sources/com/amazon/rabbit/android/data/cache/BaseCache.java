package com.amazon.rabbit.android.data.cache;

import com.google.common.base.Preconditions;
import com.google.common.cache.AbstractCache$StatsCounter;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LocalCache;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public class BaseCache<K, V> {
    protected Cache<K, V> mCache;

    public void clear() {
        ((LocalCache.LocalManualCache) this.mCache).localCache.clear();
    }

    public V get(K k2, final Callable<V> callable) throws ExecutionException {
        LocalCache.LocalManualCache localManualCache = (LocalCache.LocalManualCache) this.mCache;
        localManualCache.getClass();
        Preconditions.checkNotNull(callable);
        return localManualCache.localCache.get(k2, new CacheLoader<Object, Object>() { // from class: com.google.common.cache.LocalCache.LocalManualCache.1
            @Override // com.google.common.cache.CacheLoader
            public final Object load(Object obj) throws Exception {
                return callable.call();
            }
        });
    }

    public V getIfPresent(K k2) throws Throwable {
        LocalCache<K, V> localCache = ((LocalCache.LocalManualCache) this.mCache).localCache;
        AbstractCache$StatsCounter abstractCache$StatsCounter = localCache.globalStatsCounter;
        int iHash = localCache.hash(Preconditions.checkNotNull(k2));
        V v2 = localCache.segmentFor(iHash).get(k2, iHash);
        if (v2 == null) {
            abstractCache$StatsCounter.recordMisses();
            return v2;
        }
        abstractCache$StatsCounter.recordHits();
        return v2;
    }

    public void invalidate(K k2) {
        LocalCache.LocalManualCache localManualCache = (LocalCache.LocalManualCache) this.mCache;
        localManualCache.getClass();
        Preconditions.checkNotNull(k2);
        localManualCache.localCache.remove(k2);
    }

    public void put(K k2, V v2) {
        ((LocalCache.LocalManualCache) this.mCache).localCache.put(k2, v2);
    }

    public long size() {
        long jMax = 0;
        for (LocalCache.Segment<K, V> segment : ((LocalCache.LocalManualCache) this.mCache).localCache.segments) {
            jMax += (long) Math.max(0, segment.count);
        }
        return jMax;
    }
}
