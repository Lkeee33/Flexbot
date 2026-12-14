package org.apache.commons.collections.map;

import java.util.Comparator;
import java.util.SortedMap;
import org.apache.commons.collections.Factory;
import org.apache.commons.collections.Transformer;

/* JADX INFO: loaded from: classes20.dex */
public final class LazySortedMap extends LazyMap implements SortedMap {
    private static final long serialVersionUID = 2715322183617658933L;

    public static SortedMap decorate(SortedMap sortedMap, Factory factory) {
        return new LazySortedMap(sortedMap, factory);
    }

    public static SortedMap decorate(SortedMap sortedMap, Transformer transformer) {
        return new LazySortedMap(sortedMap, transformer);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ((SortedMap) this.map).comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return ((SortedMap) this.map).firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new LazySortedMap(((SortedMap) this.map).headMap(obj), this.factory);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ((SortedMap) this.map).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new LazySortedMap(((SortedMap) this.map).subMap(obj, obj2), this.factory);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new LazySortedMap(((SortedMap) this.map).tailMap(obj), this.factory);
    }
}
