package org.apache.commons.collections.map;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.OrderedIterator;
import org.apache.commons.collections.OrderedMap;
import org.apache.commons.collections.OrderedMapIterator;
import org.apache.commons.collections.ResettableIterator;
import org.apache.commons.collections.iterators.EmptyOrderedIterator;
import org.apache.commons.collections.iterators.EmptyOrderedMapIterator;

/* JADX INFO: loaded from: classes20.dex */
public class AbstractLinkedMap extends AbstractHashedMap implements OrderedMap {
    public transient LinkEntry header;

    public static class EntrySetIterator extends LinkIterator {
    }

    public static class KeySetIterator extends EntrySetIterator {
        @Override // org.apache.commons.collections.map.AbstractLinkedMap.LinkIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().getKey();
        }
    }

    public static class LinkEntry extends AbstractHashedMap.HashEntry {
        public LinkEntry after;
        public LinkEntry before;
    }

    public static abstract class LinkIterator implements OrderedIterator, ResettableIterator {
        public int expectedModCount;
        public LinkEntry last;
        public LinkEntry next;
        public final AbstractLinkedMap parent;

        public LinkIterator(AbstractLinkedMap abstractLinkedMap) {
            this.parent = abstractLinkedMap;
            this.next = abstractLinkedMap.header.after;
            this.expectedModCount = abstractLinkedMap.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != this.parent.header;
        }

        @Override // java.util.Iterator
        public Object next() {
            return nextEntry();
        }

        public final LinkEntry nextEntry() {
            AbstractLinkedMap abstractLinkedMap = this.parent;
            if (abstractLinkedMap.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            LinkEntry linkEntry = this.next;
            if (linkEntry == abstractLinkedMap.header) {
                throw new NoSuchElementException("No next() entry in the iteration");
            }
            this.last = linkEntry;
            this.next = linkEntry.after;
            return linkEntry;
        }

        @Override // java.util.Iterator
        public final void remove() {
            LinkEntry linkEntry = this.last;
            if (linkEntry == null) {
                throw new IllegalStateException("remove() can only be called once after next()");
            }
            AbstractLinkedMap abstractLinkedMap = this.parent;
            if (abstractLinkedMap.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            abstractLinkedMap.remove(linkEntry.getKey());
            this.last = null;
            this.expectedModCount = abstractLinkedMap.modCount;
        }

        public final String toString() {
            if (this.last == null) {
                return "Iterator[]";
            }
            StringBuffer stringBuffer = new StringBuffer("Iterator[");
            stringBuffer.append(this.last.getKey());
            stringBuffer.append("=");
            stringBuffer.append(this.last.value);
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static class LinkMapIterator extends LinkIterator implements OrderedMapIterator {
        @Override // org.apache.commons.collections.MapIterator
        public final Object getValue() {
            LinkEntry linkEntry = this.last;
            if (linkEntry != null) {
                return linkEntry.value;
            }
            throw new IllegalStateException("getValue() can only be called after next() and before remove()");
        }

        @Override // org.apache.commons.collections.map.AbstractLinkedMap.LinkIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().getKey();
        }
    }

    public static class ValuesIterator extends LinkIterator {
        @Override // org.apache.commons.collections.map.AbstractLinkedMap.LinkIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().value;
        }
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final void addEntry(AbstractHashedMap.HashEntry hashEntry, int i2) {
        LinkEntry linkEntry = (LinkEntry) hashEntry;
        LinkEntry linkEntry2 = this.header;
        linkEntry.after = linkEntry2;
        linkEntry.before = linkEntry2.before;
        linkEntry2.before.after = linkEntry;
        linkEntry2.before = linkEntry;
        this.data[i2] = hashEntry;
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        super.clear();
        LinkEntry linkEntry = this.header;
        linkEntry.after = linkEntry;
        linkEntry.before = linkEntry;
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap, java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object obj2;
        if (obj == null) {
            LinkEntry linkEntry = this.header;
            do {
                linkEntry = linkEntry.after;
                if (linkEntry == this.header) {
                    return false;
                }
            } while (linkEntry.value != null);
            return true;
        }
        LinkEntry linkEntry2 = this.header;
        do {
            linkEntry2 = linkEntry2.after;
            if (linkEntry2 != this.header) {
                obj2 = linkEntry2.value;
                if (obj == obj2) {
                    break;
                }
            } else {
                return false;
            }
        } while (!obj.equals(obj2));
        return true;
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final AbstractHashedMap.HashEntry createEntry(AbstractHashedMap.HashEntry hashEntry, int i2, Object obj, Object obj2) {
        return new LinkEntry(hashEntry, i2, obj, obj2);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final Iterator createEntrySetIterator() {
        return this.size == 0 ? EmptyOrderedIterator.INSTANCE : new EntrySetIterator(this);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final Iterator createKeySetIterator() {
        return this.size == 0 ? EmptyOrderedIterator.INSTANCE : new KeySetIterator(this);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final Iterator createValuesIterator() {
        return this.size == 0 ? EmptyOrderedIterator.INSTANCE : new ValuesIterator(this);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final void init() {
        LinkEntry linkEntry = new LinkEntry(null, -1, null, null);
        this.header = linkEntry;
        linkEntry.after = linkEntry;
        linkEntry.before = linkEntry;
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final MapIterator mapIterator() {
        return this.size == 0 ? EmptyOrderedMapIterator.INSTANCE : new LinkMapIterator(this);
    }

    @Override // org.apache.commons.collections.map.AbstractHashedMap
    public final void removeEntry(AbstractHashedMap.HashEntry hashEntry, int i2, AbstractHashedMap.HashEntry hashEntry2) {
        LinkEntry linkEntry = (LinkEntry) hashEntry;
        LinkEntry linkEntry2 = linkEntry.before;
        linkEntry2.after = linkEntry.after;
        linkEntry.after.before = linkEntry2;
        linkEntry.after = null;
        linkEntry.before = null;
        super.removeEntry(hashEntry, i2, hashEntry2);
    }
}
