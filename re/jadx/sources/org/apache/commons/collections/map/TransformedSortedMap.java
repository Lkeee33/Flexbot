package org.apache.commons.collections.map;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import org.apache.commons.collections.Transformer;

/* JADX INFO: loaded from: classes20.dex */
public final class TransformedSortedMap extends TransformedMap implements SortedMap {
    private static final long serialVersionUID = -8751771676410385778L;

    public static SortedMap decorate(SortedMap sortedMap, Transformer transformer, Transformer transformer2) {
        return new TransformedSortedMap(sortedMap, transformer, transformer2);
    }

    public static SortedMap decorateTransform(SortedMap sortedMap, Transformer transformer, Transformer transformer2) {
        TransformedSortedMap transformedSortedMap = new TransformedSortedMap(sortedMap, transformer, transformer2);
        if (sortedMap.size() > 0) {
            Map mapTransformMap = transformedSortedMap.transformMap(sortedMap);
            transformedSortedMap.clear();
            sortedMap.putAll(mapTransformMap);
        }
        return transformedSortedMap;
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
        return new TransformedSortedMap(((SortedMap) this.map).headMap(obj), this.keyTransformer, this.valueTransformer);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ((SortedMap) this.map).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new TransformedSortedMap(((SortedMap) this.map).subMap(obj, obj2), this.keyTransformer, this.valueTransformer);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new TransformedSortedMap(((SortedMap) this.map).tailMap(obj), this.keyTransformer, this.valueTransformer);
    }
}
