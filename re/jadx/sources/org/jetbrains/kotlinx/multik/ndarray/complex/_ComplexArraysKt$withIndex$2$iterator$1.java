package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.Iterator;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: _ComplexArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class _ComplexArraysKt$withIndex$2$iterator$1 implements Iterator<IndexedValue<? extends ComplexDouble>>, KMappedMarker {
    public int index;
    public final ComplexDoubleIterator iterator;

    public _ComplexArraysKt$withIndex$2$iterator$1(ComplexDoubleArray complexDoubleArray) {
        complexDoubleArray.getClass();
        this.iterator = ComplexArrayIteratorsKt.iterator(complexDoubleArray);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public final IndexedValue<? extends ComplexDouble> next() {
        int i2 = this.index;
        int i3 = i2 + 1;
        this.index = i3;
        if (i2 >= 0) {
            return new IndexedValue<>(i3, this.iterator.nextComplexDouble());
        }
        throw new ArithmeticException("Index overflow has happened.");
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
