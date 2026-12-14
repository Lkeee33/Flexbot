package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexArrayIterators.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ComplexArrayIteratorsKt {
    public static final ComplexDoubleIterator iterator(ComplexDoubleArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayComplexDoubleIterator(array);
    }

    public static final ComplexFloatIterator iterator(ComplexFloatArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayComplexFloatIterator(array);
    }
}
