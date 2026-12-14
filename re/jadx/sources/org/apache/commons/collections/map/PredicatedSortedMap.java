package org.apache.commons.collections.map;

import java.util.Comparator;
import java.util.SortedMap;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class PredicatedSortedMap extends PredicatedMap implements SortedMap {
    private static final long serialVersionUID = 3359846175935304332L;

    public static SortedMap decorate(SortedMap sortedMap, Predicate predicate, Predicate predicate2) {
        return new PredicatedSortedMap(sortedMap, predicate, predicate2);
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
        return new PredicatedSortedMap(((SortedMap) this.map).headMap(obj), this.keyPredicate, this.valuePredicate);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ((SortedMap) this.map).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new PredicatedSortedMap(((SortedMap) this.map).subMap(obj, obj2), this.keyPredicate, this.valuePredicate);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new PredicatedSortedMap(((SortedMap) this.map).tailMap(obj), this.keyPredicate, this.valuePredicate);
    }
}
