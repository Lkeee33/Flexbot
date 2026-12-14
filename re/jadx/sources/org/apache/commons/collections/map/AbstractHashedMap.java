package org.apache.commons.collections.map;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.collections.KeyValue;
import org.apache.commons.collections.MapIterator;
import org.apache.commons.collections.iterators.EmptyIterator;
import org.apache.commons.collections.iterators.EmptyMapIterator;

/* JADX INFO: loaded from: classes20.dex */
public class AbstractHashedMap extends AbstractMap implements Map {
    protected static final int DEFAULT_CAPACITY = 16;
    protected static final float DEFAULT_LOAD_FACTOR = 0.75f;
    protected static final int DEFAULT_THRESHOLD = 12;
    protected static final String GETKEY_INVALID = "getKey() can only be called after next() and before remove()";
    protected static final String GETVALUE_INVALID = "getValue() can only be called after next() and before remove()";
    protected static final int MAXIMUM_CAPACITY = 1073741824;
    protected static final String NO_NEXT_ENTRY = "No next() entry in the iteration";
    protected static final String NO_PREVIOUS_ENTRY = "No previous() entry in the iteration";
    protected static final Object NULL = new Object();
    protected static final String REMOVE_INVALID = "remove() can only be called once after next()";
    protected static final String SETVALUE_INVALID = "setValue() can only be called after next() and before remove()";
    public transient HashEntry[] data;
    public transient EntrySet entrySet;
    public transient KeySet keySet;
    public transient float loadFactor;
    public transient int modCount;
    public transient int size;
    public transient int threshold;
    public transient Values values;

    public static class EntrySet extends AbstractSet {
        public final AbstractHashedMap parent;

        public EntrySet(AbstractHashedMap abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            AbstractHashedMap abstractHashedMap = this.parent;
            abstractHashedMap.getClass();
            if (key == null) {
                key = AbstractHashedMap.NULL;
            }
            int iHash = AbstractHashedMap.hash(key);
            HashEntry[] hashEntryArr = abstractHashedMap.data;
            HashEntry hashEntry = hashEntryArr[(hashEntryArr.length - 1) & iHash];
            while (true) {
                if (hashEntry != null) {
                    if (hashEntry.hashCode == iHash && AbstractHashedMap.isEqualKey(key, hashEntry.key)) {
                        break;
                    }
                    hashEntry = hashEntry.next;
                } else {
                    hashEntry = null;
                    break;
                }
            }
            return hashEntry != null && hashEntry.equals(entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return this.parent.createEntrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !contains(obj)) {
                return false;
            }
            this.parent.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.parent.size;
        }
    }

    public static class EntrySetIterator extends HashIterator {
    }

    public static class HashEntry implements Map.Entry, KeyValue {
        public final int hashCode;
        public Object key;
        public HashEntry next;
        public Object value;

        public HashEntry(HashEntry hashEntry, int i2, Object obj, Object obj2) {
            this.next = hashEntry;
            this.hashCode = i2;
            this.key = obj;
            this.value = obj2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            boolean zEquals2;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() == null) {
                zEquals = entry.getKey() == null;
            } else {
                zEquals = getKey().equals(entry.getKey());
            }
            if (zEquals) {
                Object obj2 = this.value;
                if (obj2 == null) {
                    zEquals2 = entry.getValue() == null;
                } else {
                    zEquals2 = obj2.equals(entry.getValue());
                }
                if (zEquals2) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public final Object getKey() {
            Object obj = this.key;
            if (obj == AbstractHashedMap.NULL) {
                return null;
            }
            return obj;
        }

        @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
        public final Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int iHashCode = getKey() == null ? 0 : getKey().hashCode();
            Object obj = this.value;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            Object obj2 = this.value;
            this.value = obj;
            return obj2;
        }

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getKey());
            stringBuffer.append('=');
            stringBuffer.append(this.value);
            return stringBuffer.toString();
        }
    }

    public static abstract class HashIterator implements Iterator {
        public int expectedModCount;
        public int hashIndex;
        public HashEntry last;
        public HashEntry next;
        public final AbstractHashedMap parent;

        public HashIterator(AbstractHashedMap abstractHashedMap) {
            this.parent = abstractHashedMap;
            HashEntry[] hashEntryArr = abstractHashedMap.data;
            int length = hashEntryArr.length;
            HashEntry hashEntry = null;
            while (length > 0 && hashEntry == null) {
                length--;
                hashEntry = hashEntryArr[length];
            }
            this.next = hashEntry;
            this.hashIndex = length;
            this.expectedModCount = abstractHashedMap.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            return nextEntry();
        }

        public final HashEntry nextEntry() {
            AbstractHashedMap abstractHashedMap = this.parent;
            if (abstractHashedMap.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            HashEntry hashEntry = this.next;
            if (hashEntry == null) {
                throw new NoSuchElementException(AbstractHashedMap.NO_NEXT_ENTRY);
            }
            HashEntry[] hashEntryArr = abstractHashedMap.data;
            int i2 = this.hashIndex;
            HashEntry hashEntry2 = hashEntry.next;
            while (hashEntry2 == null && i2 > 0) {
                i2--;
                hashEntry2 = hashEntryArr[i2];
            }
            this.next = hashEntry2;
            this.hashIndex = i2;
            this.last = hashEntry;
            return hashEntry;
        }

        @Override // java.util.Iterator
        public final void remove() {
            HashEntry hashEntry = this.last;
            if (hashEntry == null) {
                throw new IllegalStateException(AbstractHashedMap.REMOVE_INVALID);
            }
            AbstractHashedMap abstractHashedMap = this.parent;
            if (abstractHashedMap.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            abstractHashedMap.remove(hashEntry.getKey());
            this.last = null;
            this.expectedModCount = abstractHashedMap.modCount;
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

    public static class HashMapIterator extends HashIterator implements MapIterator {
        @Override // org.apache.commons.collections.MapIterator
        public final Object getValue() {
            HashEntry hashEntry = this.last;
            if (hashEntry != null) {
                return hashEntry.value;
            }
            throw new IllegalStateException(AbstractHashedMap.GETVALUE_INVALID);
        }

        @Override // org.apache.commons.collections.map.AbstractHashedMap.HashIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().getKey();
        }
    }

    public static class KeySet extends AbstractSet {
        public final AbstractHashedMap parent;

        public KeySet(AbstractHashedMap abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.parent.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return this.parent.createKeySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            AbstractHashedMap abstractHashedMap = this.parent;
            boolean zContainsKey = abstractHashedMap.containsKey(obj);
            abstractHashedMap.remove(obj);
            return zContainsKey;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.parent.size;
        }
    }

    public static class KeySetIterator extends EntrySetIterator {
        @Override // org.apache.commons.collections.map.AbstractHashedMap.HashIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().getKey();
        }
    }

    public static class Values extends AbstractCollection {
        public final AbstractHashedMap parent;

        public Values(AbstractHashedMap abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            this.parent.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.parent.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return this.parent.createValuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.parent.size;
        }
    }

    public static class ValuesIterator extends HashIterator {
        @Override // org.apache.commons.collections.map.AbstractHashedMap.HashIterator, java.util.Iterator
        public final Object next() {
            return nextEntry().value;
        }
    }

    public static int hash(Object obj) {
        int iHashCode = obj.hashCode();
        int i2 = iHashCode + (~(iHashCode << 9));
        int i3 = i2 ^ (i2 >>> 14);
        int i4 = i3 + (i3 << 4);
        return i4 ^ (i4 >>> 10);
    }

    public static boolean isEqualKey(Object obj, Object obj2) {
        return obj == obj2 || obj.equals(obj2);
    }

    public void addEntry(HashEntry hashEntry, int i2) {
        this.data[i2] = hashEntry;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        HashEntry[] hashEntryArr = this.data;
        for (int length = hashEntryArr.length - 1; length >= 0; length--) {
            hashEntryArr[length] = null;
        }
        this.size = 0;
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        try {
            AbstractHashedMap abstractHashedMap = (AbstractHashedMap) super.clone();
            abstractHashedMap.data = new HashEntry[this.data.length];
            abstractHashedMap.entrySet = null;
            abstractHashedMap.keySet = null;
            abstractHashedMap.values = null;
            abstractHashedMap.modCount = 0;
            abstractHashedMap.size = 0;
            abstractHashedMap.init();
            abstractHashedMap.putAll(this);
            return abstractHashedMap;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        int iHash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        for (HashEntry hashEntry = hashEntryArr[(hashEntryArr.length - 1) & iHash]; hashEntry != null; hashEntry = hashEntry.next) {
            if (hashEntry.hashCode == iHash && isEqualKey(obj, hashEntry.key)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            int length = this.data.length;
            for (int i2 = 0; i2 < length; i2++) {
                for (HashEntry hashEntry = this.data[i2]; hashEntry != null; hashEntry = hashEntry.next) {
                    if (hashEntry.value == null) {
                        return true;
                    }
                }
            }
        } else {
            int length2 = this.data.length;
            for (int i3 = 0; i3 < length2; i3++) {
                for (HashEntry hashEntry2 = this.data[i3]; hashEntry2 != null; hashEntry2 = hashEntry2.next) {
                    Object obj2 = hashEntry2.value;
                    if (obj == obj2 || obj.equals(obj2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public HashEntry createEntry(HashEntry hashEntry, int i2, Object obj, Object obj2) {
        return new HashEntry(hashEntry, i2, obj, obj2);
    }

    public Iterator createEntrySetIterator() {
        return this.size == 0 ? EmptyIterator.INSTANCE : new EntrySetIterator(this);
    }

    public Iterator createKeySetIterator() {
        return this.size == 0 ? EmptyIterator.INSTANCE : new KeySetIterator(this);
    }

    public Iterator createValuesIterator() {
        return this.size == 0 ? EmptyIterator.INSTANCE : new ValuesIterator(this);
    }

    public final void ensureCapacity(int i2) {
        float f2 = this.loadFactor;
        HashEntry[] hashEntryArr = this.data;
        int length = hashEntryArr.length;
        if (i2 <= length) {
            return;
        }
        if (this.size == 0) {
            this.threshold = (int) (i2 * f2);
            this.data = new HashEntry[i2];
            return;
        }
        HashEntry[] hashEntryArr2 = new HashEntry[i2];
        this.modCount++;
        for (int i3 = length - 1; i3 >= 0; i3--) {
            HashEntry hashEntry = hashEntryArr[i3];
            if (hashEntry != null) {
                hashEntryArr[i3] = null;
                while (true) {
                    HashEntry hashEntry2 = hashEntry.next;
                    int i4 = hashEntry.hashCode & (i2 - 1);
                    hashEntry.next = hashEntryArr2[i4];
                    hashEntryArr2[i4] = hashEntry;
                    if (hashEntry2 == null) {
                        break;
                    } else {
                        hashEntry = hashEntry2;
                    }
                }
            }
        }
        this.threshold = (int) (i2 * f2);
        this.data = hashEntryArr2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new EntrySet(this);
        }
        return this.entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (map.size() != this.size) {
            return false;
        }
        MapIterator mapIterator = mapIterator();
        while (mapIterator.hasNext()) {
            try {
                Object next = mapIterator.next();
                Object value = mapIterator.getValue();
                if (value == null) {
                    if (map.get(next) != null || !map.containsKey(next)) {
                        return false;
                    }
                } else if (!value.equals(map.get(next))) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        int iHash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        for (HashEntry hashEntry = hashEntryArr[(hashEntryArr.length - 1) & iHash]; hashEntry != null; hashEntry = hashEntry.next) {
            if (hashEntry.hashCode == iHash && isEqualKey(obj, hashEntry.key)) {
                return hashEntry.value;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator itCreateEntrySetIterator = createEntrySetIterator();
        int iHashCode = 0;
        while (itCreateEntrySetIterator.hasNext()) {
            iHashCode += itCreateEntrySetIterator.next().hashCode();
        }
        return iHashCode;
    }

    public void init() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        if (this.keySet == null) {
            this.keySet = new KeySet(this);
        }
        return this.keySet;
    }

    public MapIterator mapIterator() {
        return this.size == 0 ? EmptyMapIterator.INSTANCE : new HashMapIterator(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int length;
        if (obj == null) {
            obj = NULL;
        }
        int iHash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        int length2 = (hashEntryArr.length - 1) & iHash;
        for (HashEntry hashEntry = hashEntryArr[length2]; hashEntry != null; hashEntry = hashEntry.next) {
            if (hashEntry.hashCode == iHash && isEqualKey(obj, hashEntry.key)) {
                Object obj3 = hashEntry.value;
                hashEntry.value = obj2;
                return obj3;
            }
        }
        this.modCount++;
        addEntry(createEntry(this.data[length2], iHash, obj, obj2), length2);
        int i2 = this.size + 1;
        this.size = i2;
        if (i2 < this.threshold || (length = this.data.length * 2) > 1073741824) {
            return null;
        }
        ensureCapacity(length);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        int size = map.size();
        if (size == 0) {
            return;
        }
        int i2 = (int) (((this.size + size) / this.loadFactor) + 1.0f);
        int i3 = 1073741824;
        if (i2 <= 1073741824) {
            int i4 = 1;
            while (i4 < i2) {
                i4 <<= 1;
            }
            if (i4 <= 1073741824) {
                i3 = i4;
            }
        }
        ensureCapacity(i3);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        int iHash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        int length = (hashEntryArr.length - 1) & iHash;
        HashEntry hashEntry = null;
        for (HashEntry hashEntry2 = hashEntryArr[length]; hashEntry2 != null; hashEntry2 = hashEntry2.next) {
            if (hashEntry2.hashCode == iHash && isEqualKey(obj, hashEntry2.key)) {
                Object obj2 = hashEntry2.value;
                this.modCount++;
                removeEntry(hashEntry2, length, hashEntry);
                this.size--;
                hashEntry2.next = null;
                hashEntry2.key = null;
                hashEntry2.value = null;
                return obj2;
            }
            hashEntry = hashEntry2;
        }
        return null;
    }

    public void removeEntry(HashEntry hashEntry, int i2, HashEntry hashEntry2) {
        if (hashEntry2 == null) {
            this.data[i2] = hashEntry.next;
        } else {
            hashEntry2.next = hashEntry.next;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        int i2 = this.size;
        if (i2 == 0) {
            return "{}";
        }
        StringBuffer stringBuffer = new StringBuffer(i2 * 32);
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        MapIterator mapIterator = mapIterator();
        boolean zHasNext = mapIterator.hasNext();
        while (zHasNext) {
            Object next = mapIterator.next();
            Object value = mapIterator.getValue();
            if (next == this) {
                next = "(this Map)";
            }
            stringBuffer.append(next);
            stringBuffer.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            stringBuffer.append(value);
            zHasNext = mapIterator.hasNext();
            if (zHasNext) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        return stringBuffer.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        if (this.values == null) {
            this.values = new Values(this);
        }
        return this.values;
    }
}
