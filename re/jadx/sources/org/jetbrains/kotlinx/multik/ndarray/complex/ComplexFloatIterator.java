package org.jetbrains.kotlinx.multik.ndarray.complex;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Iterators.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexFloatIterator;", "", "Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexFloat;", "<init>", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ComplexFloatIterator implements Iterator<ComplexFloat>, KMappedMarker {
    @Override // java.util.Iterator
    public final ComplexFloat next() {
        return ComplexFloat.m23125boximpl(mo23068nextComplexFloatokjynrY());
    }

    /* JADX INFO: renamed from: nextComplexFloat-okjynrY */
    public abstract long mo23068nextComplexFloatokjynrY();

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
