package org.jetbrains.kotlinx.multik.ndarray.data;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: MultiIndexProgression.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MultiIndexIterator implements Iterator<int[]>, KMappedMarker {
    public final int[] finalElement;
    public boolean hasNext;
    public final int[] next;
    public final int[] startElement;
    public final int step;

    public MultiIndexIterator(int[] first, int[] last, int i2) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(last, "last");
        this.step = i2;
        int[] iArrCopyOf = Arrays.copyOf(first, first.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.startElement = iArrCopyOf;
        int[] iArrCopyOf2 = Arrays.copyOf(last, last.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
        this.finalElement = iArrCopyOf2;
        boolean z2 = false;
        int iCompareTo = compareTo(first, last);
        if (i2 <= 0 ? iCompareTo >= 0 : iCompareTo <= 0) {
            z2 = true;
        }
        this.hasNext = z2;
        if (z2) {
            iArrCopyOf2 = Arrays.copyOf(first, first.length);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArrCopyOf2);
            iArrCopyOf2[lastIndex] = iArrCopyOf2[lastIndex] - i2;
        }
        this.next = iArrCopyOf2;
    }

    public static int compareTo(int[] iArr, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr != iArr2 && (iArr.length != 0 || iArr2.length != 0)) {
            if (iArr.length == 0) {
                return -1;
            }
            if (iArr2.length == 0) {
                return 1;
            }
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                int i4 = iArr2[i2];
                if (i3 < i4) {
                    return -1;
                }
                if (i3 > i4) {
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public final int[] next() {
        int[] iArr = this.startElement;
        int[] iArr2 = this.finalElement;
        int[] iArr3 = this.next;
        int i2 = this.step;
        if (i2 > 0) {
            Intrinsics.checkNotNullParameter(iArr3, "<this>");
            for (int length = iArr3.length - 1; -1 < length; length--) {
                int i3 = iArr3[length] + i2;
                if (i3 <= iArr2[length] || length == 0) {
                    iArr3[length] = i3;
                    break;
                }
                iArr3[length] = iArr[length];
            }
            if (compareTo(iArr3, iArr2) >= 0) {
                if (!this.hasNext) {
                    throw new NoSuchElementException();
                }
                this.hasNext = false;
                return iArr3;
            }
        } else {
            int i4 = -i2;
            Intrinsics.checkNotNullParameter(iArr3, "<this>");
            for (int length2 = iArr3.length - 1; -1 < length2; length2--) {
                int i5 = iArr3[length2] - i4;
                if (i5 >= iArr2[length2] || length2 == 0) {
                    iArr3[length2] = i5;
                    break;
                }
                iArr3[length2] = iArr[length2];
            }
            if (compareTo(iArr3, iArr2) <= 0) {
                if (!this.hasNext) {
                    throw new NoSuchElementException();
                }
                this.hasNext = false;
                return iArr3;
            }
        }
        return iArr3;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
