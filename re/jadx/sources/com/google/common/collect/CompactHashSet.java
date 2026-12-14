package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: classes12.dex */
public class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    public transient Object[] elements;
    public transient int[] entries;
    public transient int metadata;
    public transient int size;
    public transient Object table;

    public CompactHashSet() {
        init(3);
    }

    public CompactHashSet(int i2) {
        init(i2);
    }

    public static Object access$100(CompactHashSet compactHashSet, int i2) {
        return compactHashSet.requireElements()[i2];
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i2) {
        return new CompactHashSet<>(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e2) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(e2);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int i2 = this.size;
        int i3 = i2 + 1;
        int iSmearedHash = Hashing.smearedHash(e2);
        int iResizeTable = (1 << (this.metadata & 31)) - 1;
        int i4 = iSmearedHash & iResizeTable;
        Object obj = this.table;
        Objects.requireNonNull(obj);
        int iTableGet = CompactHashing.tableGet(obj, i4);
        if (iTableGet != 0) {
            int hashPrefix = CompactHashing.getHashPrefix(iSmearedHash, iResizeTable);
            int i5 = 0;
            while (true) {
                int i6 = iTableGet - 1;
                int i7 = iArrRequireEntries[i6];
                if (CompactHashing.getHashPrefix(i7, iResizeTable) == hashPrefix && com.google.common.base.Objects.equal(e2, objArrRequireElements[i6])) {
                    return false;
                }
                int next = CompactHashing.getNext(i7, iResizeTable);
                i5++;
                if (next == 0) {
                    if (i5 < 9) {
                        if (i3 <= iResizeTable) {
                            iArrRequireEntries[i6] = CompactHashing.maskCombine(i7, i3, iResizeTable);
                            break;
                        }
                        iResizeTable = resizeTable(iResizeTable, CompactHashing.newCapacity(iResizeTable), iSmearedHash, i2);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().add(e2);
                }
                iTableGet = next;
            }
        } else if (i3 > iResizeTable) {
            iResizeTable = resizeTable(iResizeTable, CompactHashing.newCapacity(iResizeTable), iSmearedHash, i2);
        } else {
            Object obj2 = this.table;
            Objects.requireNonNull(obj2);
            CompactHashing.tableSet(obj2, i4, i3);
        }
        int length = requireEntries().length;
        if (i3 > length && (iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i2, iSmearedHash, iResizeTable, e2);
        this.size = i3;
        this.metadata += 32;
        return true;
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
        this.elements = new Object[i2];
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.metadata += 32;
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.metadata = Ints.constrainToRange(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            setDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireElements(), 0, this.size, (Object) null);
        Object obj = this.table;
        Objects.requireNonNull(obj);
        CompactHashing.tableClear(obj);
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iSmearedHash = Hashing.smearedHash(obj);
        int i2 = (1 << (this.metadata & 31)) - 1;
        Object obj2 = this.table;
        Objects.requireNonNull(obj2);
        int iTableGet = CompactHashing.tableGet(obj2, iSmearedHash & i2);
        if (iTableGet == 0) {
            return false;
        }
        int hashPrefix = CompactHashing.getHashPrefix(iSmearedHash, i2);
        do {
            int i3 = iTableGet - 1;
            int i4 = requireEntries()[i3];
            if (CompactHashing.getHashPrefix(i4, i2) == hashPrefix && com.google.common.base.Objects.equal(obj, requireElements()[i3])) {
                return true;
            }
            iTableGet = CompactHashing.getNext(i4, i2);
        } while (iTableGet != 0);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkedHashSet convertToHashFloodingResistantImplementation() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.metadata & 31), 1.0f);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashSet.add(requireElements()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = linkedHashSet;
        this.entries = null;
        this.elements = null;
        this.metadata += 32;
        return linkedHashSet;
    }

    public final Set<E> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.size) {
            return i3;
        }
        return -1;
    }

    public void init(int i2) {
        Preconditions.checkArgument(i2 >= 0, "Expected size must be >= 0");
        this.metadata = Ints.constrainToRange(i2, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public void insertEntry(int i2, int i3, int i4, Object obj) {
        requireEntries()[i2] = CompactHashing.maskCombine(i3, 0, i4);
        requireElements()[i2] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1
            public int currentIndex;
            public int expectedMetadata;
            public int indexToRemove = -1;

            {
                this.expectedMetadata = CompactHashSet.this.metadata;
                this.currentIndex = CompactHashSet.this.firstEntryIndex();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.currentIndex >= 0;
            }

            @Override // java.util.Iterator
            public final E next() {
                CompactHashSet compactHashSet = CompactHashSet.this;
                if (compactHashSet.metadata != this.expectedMetadata) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.currentIndex;
                this.indexToRemove = i2;
                E e2 = (E) CompactHashSet.access$100(compactHashSet, i2);
                this.currentIndex = compactHashSet.getSuccessor(this.currentIndex);
                return e2;
            }

            @Override // java.util.Iterator
            public final void remove() {
                CompactHashSet compactHashSet = CompactHashSet.this;
                if (compactHashSet.metadata != this.expectedMetadata) {
                    throw new ConcurrentModificationException();
                }
                CollectPreconditions.checkRemove(this.indexToRemove >= 0);
                this.expectedMetadata += 32;
                compactHashSet.remove(CompactHashSet.access$100(compactHashSet, this.indexToRemove));
                this.currentIndex = compactHashSet.adjustAfterRemove(this.currentIndex, this.indexToRemove);
                this.indexToRemove = -1;
            }
        };
    }

    public void moveLastEntry(int i2, int i3) {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrRequireElements[i2] = null;
            iArrRequireEntries[i2] = 0;
            return;
        }
        Object obj2 = objArrRequireElements[i4];
        objArrRequireElements[i2] = obj2;
        objArrRequireElements[i4] = null;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int i2 = (1 << (this.metadata & 31)) - 1;
        Object obj2 = this.table;
        Objects.requireNonNull(obj2);
        int iRemove = CompactHashing.remove(obj, null, i2, obj2, requireEntries(), requireElements(), null);
        if (iRemove == -1) {
            return false;
        }
        moveLastEntry(iRemove, i2);
        this.size--;
        this.metadata += 32;
        return true;
    }

    public final Object[] requireElements() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public void resizeEntries(int i2) {
        this.entries = Arrays.copyOf(requireEntries(), i2);
        this.elements = Arrays.copyOf(requireElements(), i2);
    }

    public final int resizeTable(int i2, int i3, int i4, int i5) {
        Object objCreateTable = CompactHashing.createTable(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            CompactHashing.tableSet(objCreateTable, i4 & i6, i5 + 1);
        }
        Object obj = this.table;
        Objects.requireNonNull(obj);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<E> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(requireElements(), this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (!needsAllocArrays()) {
            Set<E> setDelegateOrNull = delegateOrNull();
            return setDelegateOrNull != null ? (T[]) setDelegateOrNull.toArray(tArr) : (T[]) ObjectArrays.toArrayImpl(requireElements(), 0, this.size, tArr);
        }
        if (tArr.length > 0) {
            tArr[0] = null;
        }
        return tArr;
    }
}
