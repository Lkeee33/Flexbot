package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: classes12.dex */
public class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND = new Object();
    public transient int[] entries;
    public transient EntrySetView entrySetView;
    public transient KeySetView keySetView;
    public transient Object[] keys;
    public transient int metadata;
    public transient int size;
    public transient Object table;
    public transient Object[] values;
    public transient ValuesView valuesView;

    public class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        public EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iIndexOf = compactHashMap.indexOf(entry.getKey());
                if (iIndexOf != -1 && Objects.equal(CompactHashMap.access$600(compactHashMap, iIndexOf), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new CompactHashMap<Object, Object>.Itr<Map.Entry<Object, Object>>() { // from class: com.google.common.collect.CompactHashMap.2
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Map.Entry<Object, Object> getOutput(int i2) {
                    return new MapEntry(i2);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            int iHashTableMask;
            int iRemove;
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (compactHashMap.needsAllocArrays() || (iRemove = CompactHashing.remove(entry.getKey(), entry.getValue(), (iHashTableMask = compactHashMap.hashTableMask()), CompactHashMap.access$800(compactHashMap), compactHashMap.requireEntries(), compactHashMap.requireKeys(), compactHashMap.requireValues())) == -1) {
                return false;
            }
            compactHashMap.moveLastEntry(iRemove, iHashTableMask);
            CompactHashMap.access$1210(compactHashMap);
            compactHashMap.incrementModCount();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public abstract class Itr<T> implements Iterator<T> {
        public int currentIndex;
        public int expectedMetadata;
        public int indexToRemove = -1;

        public Itr() {
            this.expectedMetadata = CompactHashMap.this.metadata;
            this.currentIndex = CompactHashMap.this.firstEntryIndex();
        }

        public abstract T getOutput(int i2);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.currentIndex >= 0;
        }

        @Override // java.util.Iterator
        public final T next() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.metadata != this.expectedMetadata) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i2 = this.currentIndex;
            this.indexToRemove = i2;
            T output = getOutput(i2);
            this.currentIndex = compactHashMap.getSuccessor(this.currentIndex);
            return output;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (compactHashMap.metadata != this.expectedMetadata) {
                throw new ConcurrentModificationException();
            }
            CollectPreconditions.checkRemove(this.indexToRemove >= 0);
            this.expectedMetadata += 32;
            compactHashMap.remove(CompactHashMap.access$100(compactHashMap, this.indexToRemove));
            this.currentIndex = compactHashMap.adjustAfterRemove(this.currentIndex, this.indexToRemove);
            this.indexToRemove = -1;
        }
    }

    public class KeySetView extends AbstractSet<K> {
        public KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new CompactHashMap<Object, Object>.Itr<Object>() { // from class: com.google.common.collect.CompactHashMap.1
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Object getOutput(int i2) {
                    return CompactHashMap.access$100(CompactHashMap.this, i2);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.keySet().remove(obj);
            }
            return compactHashMap.removeHelper(obj) != CompactHashMap.NOT_FOUND;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public final class MapEntry extends AbstractMapEntry<K, V> {
        public final K key;
        public int lastKnownIndex;

        public MapEntry(int i2) {
            this.key = (K) CompactHashMap.access$100(CompactHashMap.this, i2);
            this.lastKnownIndex = i2;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return (V) NullnessCasts.uncheckedCastNullableTToT(mapDelegateOrNull.get(this.key));
            }
            updateLastKnownIndex();
            int i2 = this.lastKnownIndex;
            return i2 == -1 ? (V) NullnessCasts.unsafeNull() : (V) CompactHashMap.access$600(compactHashMap, i2);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public final V setValue(V v2) {
            CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            K k2 = this.key;
            if (mapDelegateOrNull != null) {
                return (V) NullnessCasts.uncheckedCastNullableTToT(mapDelegateOrNull.put(k2, v2));
            }
            updateLastKnownIndex();
            int i2 = this.lastKnownIndex;
            if (i2 == -1) {
                compactHashMap.put(k2, v2);
                return (V) NullnessCasts.unsafeNull();
            }
            V v3 = (V) CompactHashMap.access$600(compactHashMap, i2);
            CompactHashMap.access$1300(compactHashMap, this.lastKnownIndex, v2);
            return v3;
        }

        public final void updateLastKnownIndex() {
            int i2 = this.lastKnownIndex;
            K k2 = this.key;
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (i2 == -1 || i2 >= compactHashMap.size() || !Objects.equal(k2, CompactHashMap.access$100(compactHashMap, this.lastKnownIndex))) {
                this.lastKnownIndex = compactHashMap.indexOf(k2);
            }
        }
    }

    public class ValuesView extends AbstractCollection<V> {
        public ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            final CompactHashMap compactHashMap = CompactHashMap.this;
            Map<K, V> mapDelegateOrNull = compactHashMap.delegateOrNull();
            return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new CompactHashMap<Object, Object>.Itr<Object>() { // from class: com.google.common.collect.CompactHashMap.3
                @Override // com.google.common.collect.CompactHashMap.Itr
                public final Object getOutput(int i2) {
                    return CompactHashMap.access$600(CompactHashMap.this, i2);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        init(3);
    }

    public CompactHashMap(int i2) {
        init(i2);
    }

    public static Object access$100(CompactHashMap compactHashMap, int i2) {
        return compactHashMap.requireKeys()[i2];
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i2 = compactHashMap.size;
        compactHashMap.size = i2 - 1;
        return i2;
    }

    public static void access$1300(CompactHashMap compactHashMap, int i2, Object obj) {
        compactHashMap.requireValues()[i2] = obj;
    }

    public static Object access$600(CompactHashMap compactHashMap, int i2) {
        return compactHashMap.requireValues()[i2];
    }

    public static Object access$800(CompactHashMap compactHashMap) {
        Object obj = compactHashMap.table;
        java.util.Objects.requireNonNull(obj);
        return obj;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i2) {
        return new CompactHashMap<>(i2);
    }

    public void accessEntry(int i2) {
    }

    public int adjustAfterRemove(int i2, int i3) {
        return i2 - 1;
    }

    public int allocArrays() {
        Preconditions.checkState(needsAllocArrays(), "Arrays already allocated");
        int i2 = this.metadata;
        int iTableSize = CompactHashing.tableSize(i2);
        this.table = CompactHashing.createTable(iTableSize);
        this.metadata = CompactHashing.maskCombine(this.metadata, 32 - Integer.numberOfLeadingZeros(iTableSize - 1), 31);
        this.entries = new int[i2];
        this.keys = new Object[i2];
        this.values = new Object[i2];
        return i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.metadata = Ints.constrainToRange(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            mapDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        Object obj = this.table;
        java.util.Objects.requireNonNull(obj);
        CompactHashing.tableClear(obj);
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.size; i2++) {
            if (Objects.equal(obj, requireValues()[i2])) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        LinkedHashMap linkedHashMapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashMapCreateHashFloodingResistantDelegate.put(requireKeys()[iFirstEntryIndex], requireValues()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = linkedHashMapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return linkedHashMapCreateHashFloodingResistantDelegate;
    }

    public LinkedHashMap createHashFloodingResistantDelegate(int i2) {
        return new LinkedHashMap(i2, 1.0f);
    }

    public final Map<K, V> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        EntrySetView entrySetView = this.entrySetView;
        if (entrySetView != null) {
            return entrySetView;
        }
        EntrySetView entrySetView2 = new EntrySetView();
        this.entrySetView = entrySetView2;
        return entrySetView2;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return (V) requireValues()[iIndexOf];
    }

    public int getSuccessor(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.size) {
            return i3;
        }
        return -1;
    }

    public final int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    public final void incrementModCount() {
        this.metadata += 32;
    }

    public final int indexOf(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iSmearedHash = Hashing.smearedHash(obj);
        int iHashTableMask = hashTableMask();
        Object obj2 = this.table;
        java.util.Objects.requireNonNull(obj2);
        int iTableGet = CompactHashing.tableGet(obj2, iSmearedHash & iHashTableMask);
        if (iTableGet == 0) {
            return -1;
        }
        int hashPrefix = CompactHashing.getHashPrefix(iSmearedHash, iHashTableMask);
        do {
            int i2 = iTableGet - 1;
            int i3 = requireEntries()[i2];
            if (CompactHashing.getHashPrefix(i3, iHashTableMask) == hashPrefix && Objects.equal(obj, requireKeys()[i2])) {
                return i2;
            }
            iTableGet = CompactHashing.getNext(i3, iHashTableMask);
        } while (iTableGet != 0);
        return -1;
    }

    public void init(int i2) {
        Preconditions.checkArgument(i2 >= 0, "Expected size must be >= 0");
        this.metadata = Ints.constrainToRange(i2, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public void insertEntry(int i2, K k2, V v2, int i3, int i4) {
        requireEntries()[i2] = CompactHashing.maskCombine(i3, 0, i4);
        requireKeys()[i2] = k2;
        requireValues()[i2] = v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        KeySetView keySetView = this.keySetView;
        if (keySetView != null) {
            return keySetView;
        }
        KeySetView keySetView2 = new KeySetView();
        this.keySetView = keySetView2;
        return keySetView2;
    }

    public void moveLastEntry(int i2, int i3) {
        Object obj = this.table;
        java.util.Objects.requireNonNull(obj);
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrRequireKeys[i2] = null;
            objArrRequireValues[i2] = null;
            iArrRequireEntries[i2] = 0;
            return;
        }
        Object obj2 = objArrRequireKeys[i4];
        objArrRequireKeys[i2] = obj2;
        objArrRequireValues[i2] = objArrRequireValues[i4];
        objArrRequireKeys[i4] = null;
        objArrRequireValues[i4] = null;
        iArrRequireEntries[i2] = iArrRequireEntries[i4];
        iArrRequireEntries[i4] = 0;
        int iSmearedHash = Hashing.smearedHash(obj2) & i3;
        int iTableGet = CompactHashing.tableGet(obj, iSmearedHash);
        if (iTableGet == size) {
            CompactHashing.tableSet(obj, iSmearedHash, i2 + 1);
            return;
        }
        while (true) {
            int i5 = iTableGet - 1;
            int i6 = iArrRequireEntries[i5];
            int next = CompactHashing.getNext(i6, i3);
            if (next == size) {
                iArrRequireEntries[i5] = CompactHashing.maskCombine(i6, i2 + 1, i3);
                return;
            }
            iTableGet = next;
        }
    }

    public final boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k2, V v2) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k2, v2);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i2 = this.size;
        int i3 = i2 + 1;
        int iSmearedHash = Hashing.smearedHash(k2);
        int iHashTableMask = hashTableMask();
        int i4 = iSmearedHash & iHashTableMask;
        Object obj = this.table;
        java.util.Objects.requireNonNull(obj);
        int iTableGet = CompactHashing.tableGet(obj, i4);
        if (iTableGet != 0) {
            int hashPrefix = CompactHashing.getHashPrefix(iSmearedHash, iHashTableMask);
            int i5 = 0;
            while (true) {
                int i6 = iTableGet - 1;
                int i7 = iArrRequireEntries[i6];
                if (CompactHashing.getHashPrefix(i7, iHashTableMask) == hashPrefix && Objects.equal(k2, objArrRequireKeys[i6])) {
                    V v3 = (V) objArrRequireValues[i6];
                    objArrRequireValues[i6] = v2;
                    accessEntry(i6);
                    return v3;
                }
                int next = CompactHashing.getNext(i7, iHashTableMask);
                i5++;
                if (next == 0) {
                    if (i5 < 9) {
                        if (i3 <= iHashTableMask) {
                            iArrRequireEntries[i6] = CompactHashing.maskCombine(i7, i3, iHashTableMask);
                            break;
                        }
                        iHashTableMask = resizeTable(iHashTableMask, CompactHashing.newCapacity(iHashTableMask), iSmearedHash, i2);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(k2, v2);
                }
                iTableGet = next;
            }
        } else if (i3 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, CompactHashing.newCapacity(iHashTableMask), iSmearedHash, i2);
        } else {
            Object obj2 = this.table;
            java.util.Objects.requireNonNull(obj2);
            CompactHashing.tableSet(obj2, i4, i3);
        }
        int length = requireEntries().length;
        if (i3 > length && (iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i2, k2, v2, iSmearedHash, iHashTableMask);
        this.size = i3;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v2 = (V) removeHelper(obj);
        if (v2 == NOT_FOUND) {
            return null;
        }
        return v2;
    }

    public final Object removeHelper(Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int iHashTableMask = hashTableMask();
        Object obj2 = this.table;
        java.util.Objects.requireNonNull(obj2);
        int iRemove = CompactHashing.remove(obj, null, iHashTableMask, obj2, requireEntries(), requireKeys(), null);
        if (iRemove == -1) {
            return NOT_FOUND;
        }
        Object obj3 = requireValues()[iRemove];
        moveLastEntry(iRemove, iHashTableMask);
        this.size--;
        incrementModCount();
        return obj3;
    }

    public final int[] requireEntries() {
        int[] iArr = this.entries;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] requireKeys() {
        Object[] objArr = this.keys;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] requireValues() {
        Object[] objArr = this.values;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public void resizeEntries(int i2) {
        this.entries = Arrays.copyOf(requireEntries(), i2);
        this.keys = Arrays.copyOf(requireKeys(), i2);
        this.values = Arrays.copyOf(requireValues(), i2);
    }

    public final int resizeTable(int i2, int i3, int i4, int i5) {
        Object objCreateTable = CompactHashing.createTable(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            CompactHashing.tableSet(objCreateTable, i4 & i6, i5 + 1);
        }
        Object obj = this.table;
        java.util.Objects.requireNonNull(obj);
        int[] iArrRequireEntries = requireEntries();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iTableGet = CompactHashing.tableGet(obj, i7);
            while (iTableGet != 0) {
                int i8 = iTableGet - 1;
                int i9 = iArrRequireEntries[i8];
                int hashPrefix = CompactHashing.getHashPrefix(i9, i2) | i7;
                int i10 = hashPrefix & i6;
                int iTableGet2 = CompactHashing.tableGet(objCreateTable, i10);
                CompactHashing.tableSet(objCreateTable, i10, iTableGet);
                iArrRequireEntries[i8] = CompactHashing.maskCombine(hashPrefix, iTableGet2, i6);
                iTableGet = CompactHashing.getNext(i9, i2);
            }
        }
        this.table = objCreateTable;
        this.metadata = CompactHashing.maskCombine(this.metadata, 32 - Integer.numberOfLeadingZeros(i6), 31);
        return i6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        ValuesView valuesView = this.valuesView;
        if (valuesView != null) {
            return valuesView;
        }
        ValuesView valuesView2 = new ValuesView();
        this.valuesView = valuesView2;
        return valuesView2;
    }
}
