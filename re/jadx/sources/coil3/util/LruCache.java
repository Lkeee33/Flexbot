package coil3.util;

import coil3.memory.RealStrongMemoryCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public class LruCache<K, V> {
    public final Map<K, V> map = Collections_jvmCommonKt.LruMutableMap$default(0, 0.0f, 3, null);
    public final long maxSize;
    public long size;

    public LruCache(long j2) {
        this.maxSize = j2;
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    public void entryRemoved(K k2, V v2, V v3) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getSize() {
        if (this.size == -1) {
            Iterator<T> it = this.map.entrySet().iterator();
            long jSafeSizeOf = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSafeSizeOf += safeSizeOf(entry.getKey(), entry.getValue());
            }
            this.size = jSafeSizeOf;
        }
        return this.size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long safeSizeOf(K k2, V v2) throws Exception {
        try {
            long j2 = ((RealStrongMemoryCache.InternalValue) v2).size;
            if (j2 >= 0) {
                return j2;
            }
            throw new IllegalStateException(("sizeOf(" + k2 + ", " + v2 + ") returned a negative value: " + j2).toString());
        } catch (Exception e2) {
            this.size = -1L;
            throw e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trimToSize(long j2) {
        while (getSize() > j2) {
            Map<K, V> map = this.map;
            if (map.isEmpty()) {
                if (getSize() != 0) {
                    throw new IllegalStateException("sizeOf() is returning inconsistent values");
                }
                return;
            }
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.first(map.entrySet());
            Object key = entry.getKey();
            Object value = entry.getValue();
            map.remove(key);
            this.size = getSize() - safeSizeOf(key, value);
            entryRemoved(key, value, null);
        }
    }
}
