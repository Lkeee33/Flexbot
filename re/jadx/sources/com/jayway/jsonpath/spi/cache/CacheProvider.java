package com.jayway.jsonpath.spi.cache;

import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.internal.Utils;

/* JADX INFO: loaded from: classes16.dex */
public class CacheProvider {
    private static Cache cache;

    public static Cache getCache() {
        if (cache == null) {
            synchronized (CacheProvider.class) {
                try {
                    if (cache == null) {
                        cache = getDefaultCache();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cache;
    }

    private static Cache getDefaultCache() {
        return new LRUCache();
    }

    public static void setCache(Cache cache2) {
        Utils.notNull(cache2, "Cache may not be null", new Object[0]);
        synchronized (CacheProvider.class) {
            try {
                if (cache != null) {
                    throw new JsonPathException("Cache provider must be configured before cache is accessed.");
                }
                cache = cache2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
