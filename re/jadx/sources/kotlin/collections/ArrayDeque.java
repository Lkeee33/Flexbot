package kotlin.collections;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0005*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "<init>", "()V", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ArrayDeque<E> extends AbstractMutableList<E> {
    private static final int defaultMinCapacity = 10;
    public Object[] elementData;
    public int head;
    public int size;
    private static final Object[] emptyElementData = new Object[0];

    public ArrayDeque() {
        this.elementData = emptyElementData;
    }

    public ArrayDeque(int i2) {
        Object[] objArr;
        if (i2 == 0) {
            objArr = emptyElementData;
        } else {
            if (i2 <= 0) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Illegal Capacity: "));
            }
            objArr = new Object[i2];
        }
        this.elementData = objArr;
    }

    public ArrayDeque(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.elementData = array;
        this.size = array.length;
        if (array.length == 0) {
            this.elementData = emptyElementData;
        }
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, size);
        if (i2 == size()) {
            addLast(e2);
            return;
        }
        if (i2 == 0) {
            addFirst(e2);
            return;
        }
        registerModification();
        ensureCapacity$1(size() + 1);
        int iPositiveMod = positiveMod(this.head + i2);
        if (i2 < ((size() + 1) >> 1)) {
            int lastIndex = iPositiveMod == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : iPositiveMod - 1;
            int i3 = this.head;
            int lastIndex2 = i3 == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : i3 - 1;
            int i4 = this.head;
            if (lastIndex >= i4) {
                Object[] objArr = this.elementData;
                objArr[lastIndex2] = objArr[i4];
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i4, i4 + 1, lastIndex + 1);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, 0, 1, lastIndex + 1);
            }
            this.elementData[lastIndex] = e2;
            this.head = lastIndex2;
        } else {
            int iPositiveMod2 = positiveMod(size() + this.head);
            if (iPositiveMod < iPositiveMod2) {
                Object[] objArr4 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, iPositiveMod + 1, iPositiveMod, iPositiveMod2);
            } else {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, 1, 0, iPositiveMod2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, iPositiveMod + 1, iPositiveMod, objArr6.length - 1);
            }
            this.elementData[iPositiveMod] = e2;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        addLast(e2);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, size);
        if (elements.isEmpty()) {
            return false;
        }
        if (i2 == size()) {
            return addAll(elements);
        }
        registerModification();
        ensureCapacity$1(elements.size() + size());
        int iPositiveMod = positiveMod(size() + this.head);
        int iPositiveMod2 = positiveMod(this.head + i2);
        int size2 = elements.size();
        if (i2 >= ((size() + 1) >> 1)) {
            int i3 = iPositiveMod2 + size2;
            if (iPositiveMod2 < iPositiveMod) {
                int i4 = size2 + iPositiveMod;
                Object[] objArr = this.elementData;
                if (i4 <= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3, iPositiveMod2, iPositiveMod);
                } else if (i3 >= objArr.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3 - objArr.length, iPositiveMod2, iPositiveMod);
                } else {
                    int length = iPositiveMod - (i4 - objArr.length);
                    ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, 0, length, iPositiveMod);
                    Object[] objArr2 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i3, iPositiveMod2, length);
                }
            } else {
                Object[] objArr3 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, size2, 0, iPositiveMod);
                Object[] objArr4 = this.elementData;
                if (i3 >= objArr4.length) {
                    ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, i3 - objArr4.length, iPositiveMod2, objArr4.length);
                } else {
                    ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr4, 0, objArr4.length - size2, objArr4.length);
                    Object[] objArr5 = this.elementData;
                    ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, i3, iPositiveMod2, objArr5.length - size2);
                }
            }
            copyCollectionElements(iPositiveMod2, elements);
            return true;
        }
        int i5 = this.head;
        int length2 = i5 - size2;
        if (iPositiveMod2 < i5) {
            Object[] objArr6 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, length2, i5, objArr6.length);
            if (size2 >= iPositiveMod2) {
                Object[] objArr7 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr7, objArr7, objArr7.length - size2, 0, iPositiveMod2);
            } else {
                Object[] objArr8 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr8, objArr8, objArr8.length - size2, 0, size2);
                Object[] objArr9 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr9, objArr9, 0, size2, iPositiveMod2);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr10, objArr10, length2, i5, iPositiveMod2);
        } else {
            Object[] objArr11 = this.elementData;
            length2 += objArr11.length;
            int i6 = iPositiveMod2 - i5;
            int length3 = objArr11.length - length2;
            if (length3 >= i6) {
                ArraysKt___ArraysJvmKt.copyInto(objArr11, objArr11, length2, i5, iPositiveMod2);
            } else {
                ArraysKt___ArraysJvmKt.copyInto(objArr11, objArr11, length2, i5, i5 + length3);
                Object[] objArr12 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr12, objArr12, 0, this.head + length3, iPositiveMod2);
            }
        }
        this.head = length2;
        copyCollectionElements(negativeMod(iPositiveMod2 - size2), elements);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        registerModification();
        ensureCapacity$1(elements.size() + size());
        copyCollectionElements(positiveMod(size() + this.head), elements);
        return true;
    }

    public final void addFirst(E e2) {
        registerModification();
        ensureCapacity$1(size() + 1);
        int i2 = this.head;
        int lastIndex = i2 == 0 ? ArraysKt___ArraysKt.getLastIndex(this.elementData) : i2 - 1;
        this.head = lastIndex;
        this.elementData[lastIndex] = e2;
        this.size = size() + 1;
    }

    public final void addLast(E e2) {
        registerModification();
        ensureCapacity$1(size() + 1);
        this.elementData[positiveMod(size() + this.head)] = e2;
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            nullifyNonEmpty(this.head, positiveMod(size() + this.head));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void copyCollectionElements(int i2, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.elementData.length;
        while (i2 < length && it.hasNext()) {
            this.elementData[i2] = it.next();
            i2++;
        }
        int i3 = this.head;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.elementData[i4] = it.next();
        }
        this.size = collection.size() + size();
    }

    public final void ensureCapacity$1(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == emptyElementData) {
            this.elementData = new Object[RangesKt___RangesKt.coerceAtLeast(i2, 10)];
            return;
        }
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int length = objArr.length;
        companion.getClass();
        Object[] objArr2 = new Object[AbstractList.Companion.newCapacity$kotlin_stdlib(length, i2)];
        Object[] objArr3 = this.elementData;
        ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr2, 0, this.head, objArr3.length);
        Object[] objArr4 = this.elementData;
        int length2 = objArr4.length;
        int i3 = this.head;
        ArraysKt___ArraysJvmKt.copyInto(objArr4, objArr2, length2 - i3, 0, i3);
        this.head = 0;
        this.elementData = objArr2;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, size);
        return (E) this.elementData[positiveMod(this.head + i2)];
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getLength() {
        return this.size;
    }

    public final int incremented(int i2) {
        if (i2 == ArraysKt___ArraysKt.getLastIndex(this.elementData)) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iPositiveMod = positiveMod(size() + this.head);
        int length = this.head;
        if (length < iPositiveMod) {
            while (length < iPositiveMod) {
                if (Intrinsics.areEqual(obj, this.elementData[length])) {
                    i2 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.head) < iPositiveMod) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (Intrinsics.areEqual(obj, this.elementData[length])) {
                i2 = this.head;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iPositiveMod; i3++) {
            if (Intrinsics.areEqual(obj, this.elementData[i3])) {
                length = i3 + this.elementData.length;
                i2 = this.head;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int lastIndex;
        int i2;
        int iPositiveMod = positiveMod(size() + this.head);
        int i3 = this.head;
        if (i3 < iPositiveMod) {
            lastIndex = iPositiveMod - 1;
            if (i3 <= lastIndex) {
                while (!Intrinsics.areEqual(obj, this.elementData[lastIndex])) {
                    if (lastIndex != i3) {
                        lastIndex--;
                    }
                }
                i2 = this.head;
                return lastIndex - i2;
            }
            return -1;
        }
        if (!isEmpty() && this.head >= iPositiveMod) {
            for (int i4 = iPositiveMod - 1; -1 < i4; i4--) {
                if (Intrinsics.areEqual(obj, this.elementData[i4])) {
                    lastIndex = i4 + this.elementData.length;
                    i2 = this.head;
                    return lastIndex - i2;
                }
            }
            lastIndex = ArraysKt___ArraysKt.getLastIndex(this.elementData);
            int i5 = this.head;
            if (i5 <= lastIndex) {
                while (!Intrinsics.areEqual(obj, this.elementData[lastIndex])) {
                    if (lastIndex != i5) {
                        lastIndex--;
                    }
                }
                i2 = this.head;
                return lastIndex - i2;
            }
        }
        return -1;
    }

    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head)];
    }

    public final int negativeMod(int i2) {
        return i2 < 0 ? i2 + this.elementData.length : i2;
    }

    public final void nullifyNonEmpty(int i2, int i3) {
        if (i2 < i3) {
            ArraysKt___ArraysJvmKt.fill(this.elementData, (Object) null, i2, i3);
            return;
        }
        Object[] objArr = this.elementData;
        ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i2, objArr.length);
        ArraysKt___ArraysJvmKt.fill(this.elementData, (Object) null, 0, i3);
    }

    public final int positiveMod(int i2) {
        Object[] objArr = this.elementData;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void registerModification() {
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        int iPositiveMod;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(size() + this.head);
            int i2 = this.head;
            if (i2 < iPositiveMod2) {
                iPositiveMod = i2;
                while (i2 < iPositiveMod2) {
                    Object obj = this.elementData[i2];
                    if (elements.contains(obj)) {
                        z2 = true;
                    } else {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    }
                    i2++;
                }
                ArraysKt___ArraysJvmKt.fill(this.elementData, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.elementData.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (elements.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.elementData[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iPositiveMod = positiveMod(i3);
                for (int i4 = 0; i4 < iPositiveMod2; i4++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (elements.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z2;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final E removeAt(int i2) {
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, size);
        if (i2 == CollectionsKt__CollectionsKt.getLastIndex(this)) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        registerModification();
        int iPositiveMod = positiveMod(this.head + i2);
        E e2 = (E) this.elementData[iPositiveMod];
        if (i2 < (size() >> 1)) {
            int i3 = this.head;
            if (iPositiveMod >= i3) {
                Object[] objArr = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i3 + 1, i3, iPositiveMod);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, 1, 0, iPositiveMod);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i4 = this.head;
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, i4 + 1, i4, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i5 = this.head;
            objArr4[i5] = null;
            this.head = incremented(i5);
        } else {
            int iPositiveMod2 = positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head);
            if (iPositiveMod <= iPositiveMod2) {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr5, objArr5, iPositiveMod, iPositiveMod + 1, iPositiveMod2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                ArraysKt___ArraysJvmKt.copyInto(objArr6, objArr6, iPositiveMod, iPositiveMod + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                ArraysKt___ArraysJvmKt.copyInto(objArr7, objArr7, 0, 1, iPositiveMod2 + 1);
            }
            this.elementData[iPositiveMod2] = null;
        }
        this.size = size() - 1;
        return e2;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.elementData;
        int i2 = this.head;
        E e2 = (E) objArr[i2];
        objArr[i2] = null;
        this.head = incremented(i2);
        this.size = size() - 1;
        return e2;
    }

    public final E removeFirstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iPositiveMod = positiveMod(CollectionsKt__CollectionsKt.getLastIndex(this) + this.head);
        Object[] objArr = this.elementData;
        E e2 = (E) objArr[iPositiveMod];
        objArr[iPositiveMod] = null;
        this.size = size() - 1;
        return e2;
    }

    public final E removeLastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, size);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == size()) {
            clear();
            return;
        }
        if (i4 == 1) {
            removeAt(i2);
            return;
        }
        registerModification();
        if (i2 < size() - i3) {
            int iPositiveMod = positiveMod(this.head + (i2 - 1));
            int iPositiveMod2 = positiveMod(this.head + (i3 - 1));
            while (i2 > 0) {
                int i5 = iPositiveMod + 1;
                int iMin = Math.min(i2, Math.min(i5, iPositiveMod2 + 1));
                Object[] objArr = this.elementData;
                int i6 = iPositiveMod2 - iMin;
                int i7 = iPositiveMod - iMin;
                ArraysKt___ArraysJvmKt.copyInto(objArr, objArr, i6 + 1, i7 + 1, i5);
                iPositiveMod = negativeMod(i7);
                iPositiveMod2 = negativeMod(i6);
                i2 -= iMin;
            }
            int iPositiveMod3 = positiveMod(this.head + i4);
            nullifyNonEmpty(this.head, iPositiveMod3);
            this.head = iPositiveMod3;
        } else {
            int iPositiveMod4 = positiveMod(this.head + i3);
            int iPositiveMod5 = positiveMod(this.head + i2);
            int size2 = size();
            while (true) {
                size2 -= i3;
                if (size2 <= 0) {
                    break;
                }
                Object[] objArr2 = this.elementData;
                i3 = Math.min(size2, Math.min(objArr2.length - iPositiveMod4, objArr2.length - iPositiveMod5));
                Object[] objArr3 = this.elementData;
                int i8 = iPositiveMod4 + i3;
                ArraysKt___ArraysJvmKt.copyInto(objArr3, objArr3, iPositiveMod5, iPositiveMod4, i8);
                iPositiveMod4 = positiveMod(i8);
                iPositiveMod5 = positiveMod(iPositiveMod5 + i3);
            }
            int iPositiveMod6 = positiveMod(size() + this.head);
            nullifyNonEmpty(negativeMod(iPositiveMod6 - i4), iPositiveMod6);
        }
        this.size = size() - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        int iPositiveMod;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iPositiveMod2 = positiveMod(size() + this.head);
            int i2 = this.head;
            if (i2 < iPositiveMod2) {
                iPositiveMod = i2;
                while (i2 < iPositiveMod2) {
                    Object obj = this.elementData[i2];
                    if (elements.contains(obj)) {
                        this.elementData[iPositiveMod] = obj;
                        iPositiveMod++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                ArraysKt___ArraysJvmKt.fill(this.elementData, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.elementData.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i2++;
                }
                iPositiveMod = positiveMod(i3);
                for (int i4 = 0; i4 < iPositiveMod2; i4++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                registerModification();
                this.size = negativeMod(iPositiveMod - this.head);
            }
        }
        return z2;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        AbstractList.Companion companion = AbstractList.INSTANCE;
        int size = size();
        companion.getClass();
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, size);
        int iPositiveMod = positiveMod(this.head + i2);
        Object[] objArr = this.elementData;
        E e3 = (E) objArr[iPositiveMod];
        objArr[iPositiveMod] = e2;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = (T[]) ArraysKt__ArraysJVMKt.arrayOfNulls(array, size());
        }
        T[] tArr = array;
        int iPositiveMod = positiveMod(size() + this.head);
        int i2 = this.head;
        if (i2 < iPositiveMod) {
            ArraysKt___ArraysJvmKt.copyInto$default(this.elementData, tArr, 0, i2, iPositiveMod, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr, tArr, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            ArraysKt___ArraysJvmKt.copyInto(objArr2, tArr, objArr2.length - this.head, 0, iPositiveMod);
        }
        return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(size(), tArr);
    }
}
