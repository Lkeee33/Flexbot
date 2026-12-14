package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexArrayIterators.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ArrayComplexDoubleIterator extends ComplexDoubleIterator {
    public final ComplexDoubleArray array;
    public int index;

    public ArrayComplexDoubleIterator(ComplexDoubleArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.index < this.array.size;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDoubleIterator
    public final ComplexDouble nextComplexDouble() {
        try {
            ComplexDoubleArray complexDoubleArray = this.array;
            int i2 = this.index;
            this.index = i2 + 1;
            return complexDoubleArray.get(i2);
        } catch (IndexOutOfBoundsException e2) {
            this.index--;
            throw new NoSuchElementException(e2.getMessage());
        }
    }
}
