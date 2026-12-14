package coil3.memory;

import coil3.Image;
import java.util.Map;

/* JADX INFO: compiled from: StrongMemoryCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EmptyStrongMemoryCache implements StrongMemoryCache {
    public final WeakMemoryCache weakMemoryCache;

    public EmptyStrongMemoryCache(WeakMemoryCache weakMemoryCache) {
        this.weakMemoryCache = weakMemoryCache;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void clear() {
    }

    @Override // coil3.memory.StrongMemoryCache
    public final MemoryCache.Value get(MemoryCache.Key key) {
        return null;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final long getSize() {
        return 0L;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final boolean remove(MemoryCache.Key key) {
        return false;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void set(MemoryCache.Key key, Image image, Map<String, ? extends Object> map, long j2) {
        this.weakMemoryCache.set(key, image, map, j2);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void trimToSize(long j2) {
    }
}
