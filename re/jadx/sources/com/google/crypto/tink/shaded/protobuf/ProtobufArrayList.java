package com.google.crypto.tink.shaded.protobuf;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes12.dex */
public final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    private static final ProtobufArrayList<Object> EMPTY_LIST;
    public E[] array;
    public int size;

    static {
        ProtobufArrayList<Object> protobufArrayList = new ProtobufArrayList<>(new Object[0], 0);
        EMPTY_LIST = protobufArrayList;
        protobufArrayList.isMutable = false;
    }

    public ProtobufArrayList() {
        this(new Object[10], 0);
    }

    public ProtobufArrayList(E[] eArr, int i2) {
        this.array = eArr;
        this.size = i2;
    }

    private static <E> E[] createArray(int i2) {
        return (E[]) new Object[i2];
    }

    public static <E> ProtobufArrayList<E> emptyList() {
        return (ProtobufArrayList<E>) EMPTY_LIST;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        int i3;
        ensureIsMutable();
        if (i2 < 0 || i2 > (i3 = this.size)) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index:", ", Size:");
            sbM.append(this.size);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        E[] eArr = this.array;
        if (i3 < eArr.length) {
            System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
        } else {
            E[] eArr2 = (E[]) createArray(Exif$$ExternalSyntheticOutline0.m(i3, 3, 2, 1));
            System.arraycopy(this.array, 0, eArr2, 0, i2);
            System.arraycopy(this.array, i2, eArr2, i2 + 1, this.size - i2);
            this.array = eArr2;
        }
        this.array[i2] = e2;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        ensureIsMutable();
        int i2 = this.size;
        E[] eArr = this.array;
        if (i2 == eArr.length) {
            this.array = (E[]) Arrays.copyOf(eArr, ((i2 * 3) / 2) + 1);
        }
        E[] eArr2 = this.array;
        int i3 = this.size;
        this.size = i3 + 1;
        eArr2[i3] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void ensureIndexInRange$5(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index:", ", Size:");
            sbM.append(this.size);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        ensureIndexInRange$5(i2);
        return this.array[i2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList
    public final Internal.ProtobufList mutableCopyWithCapacity(int i2) {
        if (i2 >= this.size) {
            return new ProtobufArrayList(Arrays.copyOf(this.array, i2), this.size);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        ensureIsMutable();
        ensureIndexInRange$5(i2);
        E[] eArr = this.array;
        E e2 = eArr[i2];
        int i3 = this.size;
        if (i2 < i3 - 1) {
            System.arraycopy(eArr, i2 + 1, eArr, i2, (i3 - i2) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        ensureIsMutable();
        ensureIndexInRange$5(i2);
        E[] eArr = this.array;
        E e3 = eArr[i2];
        eArr[i2] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }
}
