package coil3.memory;

import coil3.Image;
import java.util.Map;

/* JADX INFO: compiled from: WeakMemoryCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface WeakMemoryCache {
    void clear();

    MemoryCache.Value get(MemoryCache.Key key);

    boolean remove(MemoryCache.Key key);

    void set(MemoryCache.Key key, Image image, Map<String, ? extends Object> map, long j2);
}
