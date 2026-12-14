package org.apache.commons.collections.map;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.iterators.AbstractIteratorDecorator;
import org.apache.commons.collections.keyvalue.AbstractMapEntryDecorator;
import org.apache.commons.collections.set.AbstractSetDecorator;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractInputCheckedMapDecorator extends AbstractMapDecorator {

    public static class EntrySet extends AbstractSetDecorator {
        public final AbstractInputCheckedMapDecorator parent;

        public EntrySet(Set set, AbstractInputCheckedMapDecorator abstractInputCheckedMapDecorator) {
            super(set);
            this.parent = abstractInputCheckedMapDecorator;
        }

        @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new EntrySetIterator(this.collection.iterator(), this.parent);
        }

        @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
        public final Object[] toArray() {
            Object[] array = this.collection.toArray();
            for (int i2 = 0; i2 < array.length; i2++) {
                array[i2] = new MapEntry((Map.Entry) array[i2], this.parent);
            }
            return array;
        }

        @Override // org.apache.commons.collections.collection.AbstractCollectionDecorator, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            Object[] array = this.collection.toArray(objArr.length > 0 ? (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 0) : objArr);
            for (int i2 = 0; i2 < array.length; i2++) {
                array[i2] = new MapEntry((Map.Entry) array[i2], this.parent);
            }
            if (array.length > objArr.length) {
                return array;
            }
            System.arraycopy(array, 0, objArr, 0, array.length);
            if (objArr.length > array.length) {
                objArr[array.length] = null;
            }
            return objArr;
        }
    }

    public static class EntrySetIterator extends AbstractIteratorDecorator {
        public final AbstractInputCheckedMapDecorator parent;

        public EntrySetIterator(Iterator it, AbstractInputCheckedMapDecorator abstractInputCheckedMapDecorator) {
            super(it);
            this.parent = abstractInputCheckedMapDecorator;
        }

        @Override // java.util.Iterator
        public final Object next() {
            return new MapEntry((Map.Entry) this.iterator.next(), this.parent);
        }
    }

    public static class MapEntry extends AbstractMapEntryDecorator {
        public final AbstractInputCheckedMapDecorator parent;

        public MapEntry(Map.Entry entry, AbstractInputCheckedMapDecorator abstractInputCheckedMapDecorator) {
            super(entry);
            this.parent = abstractInputCheckedMapDecorator;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            return this.entry.setValue(this.parent.checkSetValue(obj));
        }
    }

    public abstract Object checkSetValue(Object obj);

    @Override // org.apache.commons.collections.map.AbstractMapDecorator, java.util.Map
    public final Set entrySet() {
        boolean zIsSetValueChecking = isSetValueChecking();
        Map map = this.map;
        return zIsSetValueChecking ? new EntrySet(map.entrySet(), this) : map.entrySet();
    }

    public boolean isSetValueChecking() {
        return true;
    }
}
