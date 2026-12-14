package org.apache.commons.collections.map;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.collections.OrderedMap;
import org.apache.commons.collections.iterators.AbstractIteratorDecorator;
import org.apache.commons.collections.keyvalue.AbstractMapEntry;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes20.dex */
public class ListOrderedMap extends AbstractMapDecorator implements OrderedMap, Serializable {
    private static final long serialVersionUID = 2728177751851003750L;
    public final ArrayList insertOrder;

    /* JADX INFO: renamed from: org.apache.commons.collections.map.ListOrderedMap$1, reason: invalid class name */
    public final class AnonymousClass1 extends AbstractIteratorDecorator {
        @Override // java.util.Iterator
        public final Object next() {
            return ((Map.Entry) this.iterator.next()).getValue();
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.collections.map.ListOrderedMap$2, reason: invalid class name */
    public final class AnonymousClass2 extends AbstractIteratorDecorator {
        @Override // java.util.Iterator
        public final Object next() {
            return ((Map.Entry) this.iterator.next()).getKey();
        }
    }

    public static class EntrySetView extends AbstractSet {
        public Set entrySet;
        public final List insertOrder;
        public final ListOrderedMap parent;

        public EntrySetView(ListOrderedMap listOrderedMap, ArrayList arrayList) {
            this.parent = listOrderedMap;
            this.insertOrder = arrayList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return getEntrySet().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection collection) {
            return getEntrySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return getEntrySet().equals(obj);
        }

        public final Set getEntrySet() {
            if (this.entrySet == null) {
                this.entrySet = this.parent.map.entrySet();
            }
            return this.entrySet;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return getEntrySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return this.parent.map.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new ListOrderedIterator(this.parent, this.insertOrder);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !getEntrySet().contains(obj)) {
                return false;
            }
            this.parent.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.parent.map.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            return getEntrySet().toString();
        }
    }

    public static class KeySetView extends AbstractSet {
        public final ListOrderedMap parent;

        public KeySetView(ListOrderedMap listOrderedMap) {
            this.parent = listOrderedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.parent.map.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new AnonymousClass2(((EntrySetView) this.parent.entrySet()).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.parent.map.size();
        }
    }

    public static class ListOrderedIterator extends AbstractIteratorDecorator {
        public Object last;
        public final ListOrderedMap parent;

        public ListOrderedIterator(ListOrderedMap listOrderedMap, List list) {
            super(list.iterator());
            this.last = null;
            this.parent = listOrderedMap;
        }

        @Override // java.util.Iterator
        public final Object next() {
            Object next = this.iterator.next();
            this.last = next;
            return new ListOrderedMapEntry(this.parent, next);
        }

        @Override // org.apache.commons.collections.iterators.AbstractIteratorDecorator, java.util.Iterator
        public final void remove() {
            super.remove();
            this.parent.map.remove(this.last);
        }
    }

    public static class ListOrderedMapEntry extends AbstractMapEntry {
        public final ListOrderedMap parent;

        public ListOrderedMapEntry(ListOrderedMap listOrderedMap, Object obj) {
            this.key = obj;
            this.parent = listOrderedMap;
        }

        @Override // org.apache.commons.collections.KeyValue
        public final Object getValue() {
            return this.parent.get(this.key);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            return this.parent.map.put(this.key, obj);
        }
    }

    public static class ValuesView extends AbstractList {
        public final ListOrderedMap parent;

        public ValuesView(ListOrderedMap listOrderedMap) {
            this.parent = listOrderedMap;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return this.parent.containsValue(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i2) {
            ListOrderedMap listOrderedMap = this.parent;
            return listOrderedMap.get(listOrderedMap.insertOrder.get(i2));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator iterator() {
            return new AnonymousClass1(((EntrySetView) this.parent.entrySet()).iterator());
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object remove(int i2) {
            ListOrderedMap listOrderedMap = this.parent;
            return listOrderedMap.remove(listOrderedMap.insertOrder.get(i2));
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i2, Object obj) {
            ListOrderedMap listOrderedMap = this.parent;
            return listOrderedMap.put(listOrderedMap.insertOrder.get(i2), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.parent.map.size();
        }
    }

    public ListOrderedMap() {
        this(new HashMap());
    }

    public ListOrderedMap(Map map) {
        super(map);
        ArrayList arrayList = new ArrayList();
        this.insertOrder = arrayList;
        arrayList.addAll(map.keySet());
    }

    public static OrderedMap decorate(Map map) {
        return new ListOrderedMap(map);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void clear() {
        this.map.clear();
        this.insertOrder.clear();
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Set entrySet() {
        return new EntrySetView(this, this.insertOrder);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Set keySet() {
        return new KeySetView(this);
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object put(Object obj, Object obj2) {
        Map map = this.map;
        if (map.containsKey(obj)) {
            return map.put(obj, obj2);
        }
        Object objPut = map.put(obj, obj2);
        this.insertOrder.add(obj);
        return objPut;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Object remove(Object obj) {
        Object objRemove = this.map.remove(obj);
        this.insertOrder.remove(obj);
        return objRemove;
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator
    public final String toString() {
        if (this.map.isEmpty()) {
            return "{}";
        }
        StringBuffer stringBuffer = new StringBuffer(VectorFormat.DEFAULT_PREFIX);
        boolean z2 = true;
        for (Map.Entry entry : (EntrySetView) entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (z2) {
                z2 = false;
            } else {
                stringBuffer.append(", ");
            }
            if (key == this) {
                key = "(this Map)";
            }
            stringBuffer.append(key);
            stringBuffer.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            stringBuffer.append(value);
        }
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Collection values() {
        return new ValuesView(this);
    }
}
