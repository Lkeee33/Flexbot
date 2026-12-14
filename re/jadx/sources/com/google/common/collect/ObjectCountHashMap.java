package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class ObjectCountHashMap<K> {
    static final float DEFAULT_LOAD_FACTOR = 1.0f;
    static final int DEFAULT_SIZE = 3;
    private static final long HASH_MASK = -4294967296L;
    private static final int MAXIMUM_CAPACITY = 1073741824;
    private static final long NEXT_MASK = 4294967295L;
    static final int UNSET = -1;
    public transient long[] entries;
    public transient Object[] keys;
    public transient float loadFactor;
    public transient int modCount;
    public transient int size;
    public transient int[] table;
    public transient int threshold;
    public transient int[] values;

    public class MapEntry extends Multisets.AbstractEntry<K> {
        public final K key;
        public int lastKnownIndex;

        public MapEntry(int i2) {
            this.key = (K) ObjectCountHashMap.this.keys[i2];
            this.lastKnownIndex = i2;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            int i2 = this.lastKnownIndex;
            K k2 = this.key;
            ObjectCountHashMap objectCountHashMap = ObjectCountHashMap.this;
            if (i2 == -1 || i2 >= objectCountHashMap.size || !Objects.equal(k2, objectCountHashMap.keys[i2])) {
                this.lastKnownIndex = objectCountHashMap.indexOf(k2);
            }
            int i3 = this.lastKnownIndex;
            if (i3 == -1) {
                return 0;
            }
            return objectCountHashMap.values[i3];
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final K getElement() {
            return this.key;
        }
    }

    public ObjectCountHashMap() {
        init(3);
    }

    public ObjectCountHashMap(int i2) {
        init(i2);
    }

    public static <K> ObjectCountHashMap<K> create() {
        return new ObjectCountHashMap<>();
    }

    public static <K> ObjectCountHashMap<K> createWithExpectedSize(int i2) {
        return new ObjectCountHashMap<>(i2);
    }

    private static int getHash(long j2) {
        return (int) (j2 >>> 32);
    }

    private static int getNext(long j2) {
        return (int) j2;
    }

    private static long[] newEntries(int i2) {
        long[] jArr = new long[i2];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] newTable(int i2) {
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private static long swapNext(long j2, int i2) {
        return (j2 & HASH_MASK) | (4294967295L & ((long) i2));
    }

    public void clear() {
        this.modCount++;
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, 0);
        Arrays.fill(this.table, -1);
        Arrays.fill(this.entries, -1L);
        this.size = 0;
    }

    public final void ensureCapacity(int i2) {
        if (i2 > this.entries.length) {
            resizeEntries(i2);
        }
        if (i2 >= this.threshold) {
            resizeTable(Math.max(2, Integer.highestOneBit(i2 - 1) << 1));
        }
    }

    public int firstIndex() {
        return this.size == 0 ? -1 : 0;
    }

    public final int get(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return 0;
        }
        return this.values[iIndexOf];
    }

    public final K getKey(int i2) {
        Preconditions.checkElementIndex(i2, this.size);
        return (K) this.keys[i2];
    }

    public final int getValue(int i2) {
        Preconditions.checkElementIndex(i2, this.size);
        return this.values[i2];
    }

    public final int indexOf(Object obj) {
        int iSmearedHash = Hashing.smearedHash(obj);
        int[] iArr = this.table;
        int next = iArr[(iArr.length - 1) & iSmearedHash];
        while (next != -1) {
            long j2 = this.entries[next];
            if (getHash(j2) == iSmearedHash && Objects.equal(obj, this.keys[next])) {
                return next;
            }
            next = getNext(j2);
        }
        return -1;
    }

    public void init(int i2) {
        Preconditions.checkArgument(i2 >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(true, "Illegal load factor");
        int iClosedTableSize = Hashing.closedTableSize(i2, 1.0f);
        this.table = newTable(iClosedTableSize);
        this.loadFactor = 1.0f;
        this.keys = new Object[i2];
        this.values = new int[i2];
        this.entries = newEntries(i2);
        this.threshold = Math.max(1, (int) (iClosedTableSize * 1.0f));
    }

    public void insertEntry(int i2, int i3, int i4, Object obj) {
        this.entries[i2] = (((long) i4) << 32) | 4294967295L;
        this.keys[i2] = obj;
        this.values[i2] = i3;
    }

    public void moveLastEntry(int i2) {
        int i3 = this.size - 1;
        if (i2 >= i3) {
            this.keys[i2] = null;
            this.values[i2] = 0;
            this.entries[i2] = -1;
            return;
        }
        Object[] objArr = this.keys;
        objArr[i2] = objArr[i3];
        int[] iArr = this.values;
        iArr[i2] = iArr[i3];
        objArr[i3] = null;
        iArr[i3] = 0;
        long[] jArr = this.entries;
        long j2 = jArr[i3];
        jArr[i2] = j2;
        jArr[i3] = -1;
        int hash = getHash(j2);
        int[] iArr2 = this.table;
        int length = hash & (iArr2.length - 1);
        int i4 = iArr2[length];
        if (i4 == i3) {
            iArr2[length] = i2;
            return;
        }
        while (true) {
            long j3 = this.entries[i4];
            int next = getNext(j3);
            if (next == i3) {
                this.entries[i4] = swapNext(j3, i2);
                return;
            }
            i4 = next;
        }
    }

    public int nextIndex(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.size) {
            return i3;
        }
        return -1;
    }

    public int nextIndexAfterRemove(int i2, int i3) {
        return i2 - 1;
    }

    public final int put(int i2, Object obj) {
        CollectPreconditions.checkPositive(i2, "count");
        long[] jArr = this.entries;
        Object[] objArr = this.keys;
        int[] iArr = this.values;
        int iSmearedHash = Hashing.smearedHash(obj);
        int[] iArr2 = this.table;
        int length = (iArr2.length - 1) & iSmearedHash;
        int i3 = this.size;
        int i4 = iArr2[length];
        if (i4 == -1) {
            iArr2[length] = i3;
        } else {
            while (true) {
                long j2 = jArr[i4];
                if (getHash(j2) == iSmearedHash && Objects.equal(obj, objArr[i4])) {
                    int i5 = iArr[i4];
                    iArr[i4] = i2;
                    return i5;
                }
                int next = getNext(j2);
                if (next == -1) {
                    jArr[i4] = swapNext(j2, i3);
                    break;
                }
                i4 = next;
            }
        }
        if (i3 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i6 = i3 + 1;
        int length2 = this.entries.length;
        if (i6 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i7 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i7 != length2) {
                resizeEntries(i7);
            }
        }
        insertEntry(i3, i2, iSmearedHash, obj);
        this.size = i6;
        if (i3 >= this.threshold) {
            resizeTable(this.table.length * 2);
        }
        this.modCount++;
        return 0;
    }

    public final int remove(int i2, Object obj) {
        int[] iArr = this.table;
        int length = (iArr.length - 1) & i2;
        int i3 = iArr[length];
        if (i3 == -1) {
            return 0;
        }
        int i4 = -1;
        while (true) {
            if (getHash(this.entries[i3]) == i2 && Objects.equal(obj, this.keys[i3])) {
                int i5 = this.values[i3];
                if (i4 == -1) {
                    this.table[length] = getNext(this.entries[i3]);
                } else {
                    long[] jArr = this.entries;
                    jArr[i4] = swapNext(jArr[i4], getNext(jArr[i3]));
                }
                moveLastEntry(i3);
                this.size--;
                this.modCount++;
                return i5;
            }
            int next = getNext(this.entries[i3]);
            if (next == -1) {
                return 0;
            }
            i4 = i3;
            i3 = next;
        }
    }

    public final int removeEntry(int i2) {
        return remove(getHash(this.entries[i2]), this.keys[i2]);
    }

    public void resizeEntries(int i2) {
        this.keys = Arrays.copyOf(this.keys, i2);
        this.values = Arrays.copyOf(this.values, i2);
        long[] jArr = this.entries;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i2);
        if (i2 > length) {
            Arrays.fill(jArrCopyOf, length, i2, -1L);
        }
        this.entries = jArrCopyOf;
    }

    public final void resizeTable(int i2) {
        if (this.table.length >= 1073741824) {
            this.threshold = Integer.MAX_VALUE;
            return;
        }
        int i3 = ((int) (i2 * this.loadFactor)) + 1;
        int[] iArrNewTable = newTable(i2);
        long[] jArr = this.entries;
        int length = iArrNewTable.length - 1;
        for (int i4 = 0; i4 < this.size; i4++) {
            int hash = getHash(jArr[i4]);
            int i5 = hash & length;
            int i6 = iArrNewTable[i5];
            iArrNewTable[i5] = i4;
            jArr[i4] = (((long) hash) << 32) | (((long) i6) & 4294967295L);
        }
        this.threshold = i3;
        this.table = iArrNewTable;
    }
}
