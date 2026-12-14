package com.google.common.cache;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class CacheStats {
    public final boolean equals(Object obj) {
        return obj instanceof CacheStats;
    }

    public final int hashCode() {
        return Objects.hashCode(0L, 0L, 0L, 0L, 0L, 0L);
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(0L, "hitCount");
        stringHelper.add(0L, "missCount");
        stringHelper.add(0L, "loadSuccessCount");
        stringHelper.add(0L, "loadExceptionCount");
        stringHelper.add(0L, "totalLoadTime");
        stringHelper.add(0L, "evictionCount");
        return stringHelper.toString();
    }
}
