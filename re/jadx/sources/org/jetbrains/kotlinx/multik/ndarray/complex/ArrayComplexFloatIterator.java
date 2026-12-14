package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexArrayIterators.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ArrayComplexFloatIterator extends ComplexFloatIterator {
    public final ComplexFloatArray array;
    public int index;

    public ArrayComplexFloatIterator(ComplexFloatArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.size;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloatIterator
    /* JADX INFO: renamed from: nextComplexFloat-okjynrY, reason: not valid java name */
    public final long mo23068nextComplexFloatokjynrY() {
        try {
            ComplexFloatArray complexFloatArray = this.array;
            int i2 = this.index;
            this.index = i2 + 1;
            return complexFloatArray.m23175get2W_mZXY(i2);
        } catch (IndexOutOfBoundsException e2) {
            this.index--;
            throw new NoSuchElementException(e2.getMessage());
        }
    }
}
