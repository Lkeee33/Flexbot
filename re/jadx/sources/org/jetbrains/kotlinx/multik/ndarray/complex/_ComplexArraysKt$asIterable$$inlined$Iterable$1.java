package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Iterables.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class _ComplexArraysKt$asIterable$$inlined$Iterable$1 implements Iterable<ComplexFloat>, KMappedMarker {
    public final /* synthetic */ ComplexFloatArray $this_asIterable$inlined;

    public _ComplexArraysKt$asIterable$$inlined$Iterable$1(ComplexFloatArray complexFloatArray) {
        this.$this_asIterable$inlined = complexFloatArray;
    }

    @Override // java.lang.Iterable
    public final Iterator<ComplexFloat> iterator() {
        ComplexFloatArray complexFloatArray = this.$this_asIterable$inlined;
        complexFloatArray.getClass();
        return ComplexArrayIteratorsKt.iterator(complexFloatArray);
    }
}
