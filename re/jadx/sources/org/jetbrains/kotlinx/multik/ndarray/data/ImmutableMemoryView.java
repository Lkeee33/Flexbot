package org.jetbrains.kotlinx.multik.ndarray.data;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDoubleArray;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloatArray;

/* JADX INFO: compiled from: MemoryView.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface ImmutableMemoryView<T> extends Iterable<T>, KMappedMarker {

    /* JADX INFO: compiled from: MemoryView.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ MemoryView copyInto$default(ImmutableMemoryView immutableMemoryView, MemoryView memoryView, int i2, int i3, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
            }
            if ((i5 & 2) != 0) {
                i2 = 0;
            }
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            if ((i5 & 8) != 0) {
                i4 = immutableMemoryView.getSize();
            }
            return immutableMemoryView.copyInto(memoryView, i2, i3, i4);
        }
    }

    MemoryView<T> copyInto(MemoryView<T> memoryView, int i2, int i3, int i4);

    ImmutableMemoryView<T> copyOf();

    T get(int i2);

    ComplexDoubleArray getComplexDoubleArray();

    ComplexFloatArray getComplexFloatArray();

    double[] getDoubleArray();

    DataType getDtype();

    float[] getFloatArray();

    int[] getIntArray();

    long[] getLongArray();

    int getSize();

    @Override // java.lang.Iterable
    Iterator<T> iterator();
}
