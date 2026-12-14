package org.apache.commons.collections.map;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import org.apache.commons.collections.collection.UnmodifiableCollection;
import org.apache.commons.collections.set.UnmodifiableSet;

/* JADX INFO: loaded from: classes20.dex */
public final class FixedSizeSortedMap extends AbstractSortedMapDecorator implements Serializable {
    private static final long serialVersionUID = 3126019624511683653L;

    public static SortedMap decorate(SortedMap sortedMap) {
        return new FixedSizeSortedMap(sortedMap);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Map is fixed size");
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Set entrySet() {
        return UnmodifiableSet.decorate(this.map.entrySet());
    }

    @Override // org.apache.commons.collections.map.AbstractSortedMapDecorator
    public final SortedMap getSortedMap() {
        return (SortedMap) this.map;
    }

    @Override // org.apache.commons.collections.map.AbstractSortedMapDecorator, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new FixedSizeSortedMap(((SortedMap) this.map).headMap(obj));
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Set keySet() {
        return UnmodifiableSet.decorate(this.map.keySet());
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Map map = this.map;
        if (map.containsKey(obj)) {
            return map.put(obj, obj2);
        }
        throw new IllegalArgumentException("Cannot put new key/value pair - Map is fixed size");
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void putAll(Map map) {
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                throw new IllegalArgumentException("Cannot put new key/value pair - Map is fixed size");
            }
        }
        this.map.putAll(map);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Map is fixed size");
    }

    @Override // org.apache.commons.collections.map.AbstractSortedMapDecorator, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new FixedSizeSortedMap(((SortedMap) this.map).subMap(obj, obj2));
    }

    @Override // org.apache.commons.collections.map.AbstractSortedMapDecorator, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new FixedSizeSortedMap(((SortedMap) this.map).tailMap(obj));
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Collection values() {
        return UnmodifiableCollection.decorate(this.map.values());
    }
}
