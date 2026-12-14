package org.jetbrains.kotlinx.multik.ndarray.data;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: NDArrayIterator.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class NDArrayIterator<T> implements Iterator<T>, KMappedMarker {
    public final MemoryView<T> data;
    public final int[] index;
    public final int offset;
    public final int[] shape;
    public final int[] strides;

    public NDArrayIterator(MemoryView<T> data, int i2, int[] strides, int[] shape) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strides, "strides");
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.data = data;
        this.offset = i2;
        this.strides = strides;
        this.shape = shape;
        this.index = new int[shape.length];
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int[] iArr = this.shape;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.index[i2] >= iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        int[] iArr;
        int[] iArr2 = this.shape;
        int length = iArr2.length;
        int i2 = this.offset;
        int i3 = 0;
        while (true) {
            iArr = this.index;
            if (i3 >= length) {
                break;
            }
            i2 += this.strides[i3] * iArr[i3];
            i3++;
        }
        int length2 = iArr2.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                break;
            }
            int i4 = iArr[length2] + 1;
            if (i4 < iArr2[length2] || length2 == 0) {
                iArr[length2] = i4;
                break;
            }
            iArr[length2] = 0;
        }
        return this.data.get(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
