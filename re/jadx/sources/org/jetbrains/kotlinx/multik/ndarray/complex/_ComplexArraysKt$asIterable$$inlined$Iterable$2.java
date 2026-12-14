package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class _ComplexArraysKt$asIterable$$inlined$Iterable$2 implements Iterable<ComplexDouble>, KMappedMarker {
    public final /* synthetic */ ComplexDoubleArray $this_asIterable$inlined;

    public _ComplexArraysKt$asIterable$$inlined$Iterable$2(ComplexDoubleArray complexDoubleArray) {
        this.$this_asIterable$inlined = complexDoubleArray;
    }

    @Override // java.lang.Iterable
    public final Iterator<ComplexDouble> iterator() {
        ComplexDoubleArray complexDoubleArray = this.$this_asIterable$inlined;
        complexDoubleArray.getClass();
        return ComplexArrayIteratorsKt.iterator(complexDoubleArray);
    }
}
