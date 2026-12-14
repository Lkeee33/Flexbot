package org.jetbrains.kotlinx.multik.ndarray.data;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ranges.IntRange;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDoubleArray;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloat;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloatArray;

/* JADX INFO: compiled from: MemoryView.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\b\u0005\u0006\u0007\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryView;", ExifInterface.GPS_DIRECTION_TRUE, "Lorg/jetbrains/kotlinx/multik/ndarray/data/ImmutableMemoryView;", "<init>", "()V", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewByteArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewComplexDoubleArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewComplexFloatArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewDoubleArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewFloatArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewIntArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewLongArray;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/MemoryViewShortArray;", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class MemoryView<T> implements ImmutableMemoryView<T> {
    private MemoryView() {
    }

    public /* synthetic */ MemoryView(int i2) {
        this();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public abstract MemoryView<T> copyOf();

    /* JADX WARN: Multi-variable type inference failed */
    public void divAssign(T t2) {
        if ((this instanceof MemoryViewFloatArray) && (t2 instanceof Float)) {
            MemoryViewFloatArray memoryViewFloatArray = (MemoryViewFloatArray) this;
            float fFloatValue = ((Number) t2).floatValue();
            IntRange intRange = memoryViewFloatArray.indices;
            int i2 = intRange.first;
            int i3 = intRange.last;
            if (i2 > i3) {
                return;
            }
            while (true) {
                float[] fArr = memoryViewFloatArray.data;
                fArr[i2] = fArr[i2] / fFloatValue;
                if (i2 == i3) {
                    return;
                } else {
                    i2++;
                }
            }
        } else if ((this instanceof MemoryViewIntArray) && (t2 instanceof Integer)) {
            MemoryViewIntArray memoryViewIntArray = (MemoryViewIntArray) this;
            int iIntValue = ((Number) t2).intValue();
            IntRange intRange2 = memoryViewIntArray.indices;
            int i4 = intRange2.first;
            int i5 = intRange2.last;
            if (i4 > i5) {
                return;
            }
            while (true) {
                int[] iArr = memoryViewIntArray.data;
                iArr[i4] = iArr[i4] + iIntValue;
                if (i4 == i5) {
                    return;
                } else {
                    i4++;
                }
            }
        } else if ((this instanceof MemoryViewDoubleArray) && (t2 instanceof Double)) {
            MemoryViewDoubleArray memoryViewDoubleArray = (MemoryViewDoubleArray) this;
            double dDoubleValue = ((Number) t2).doubleValue();
            IntRange intRange3 = memoryViewDoubleArray.indices;
            int i6 = intRange3.first;
            int i7 = intRange3.last;
            if (i6 > i7) {
                return;
            }
            while (true) {
                double[] dArr = memoryViewDoubleArray.data;
                dArr[i6] = dArr[i6] / dDoubleValue;
                if (i6 == i7) {
                    return;
                } else {
                    i6++;
                }
            }
        } else if ((this instanceof MemoryViewLongArray) && (t2 instanceof Long)) {
            MemoryViewLongArray memoryViewLongArray = (MemoryViewLongArray) this;
            long jLongValue = ((Number) t2).longValue();
            IntRange intRange4 = memoryViewLongArray.indices;
            int i8 = intRange4.first;
            int i9 = intRange4.last;
            if (i8 > i9) {
                return;
            }
            while (true) {
                long[] jArr = memoryViewLongArray.data;
                jArr[i8] = jArr[i8] / jLongValue;
                if (i8 == i9) {
                    return;
                } else {
                    i8++;
                }
            }
        } else if ((this instanceof MemoryViewShortArray) && (t2 instanceof Short)) {
            MemoryViewShortArray memoryViewShortArray = (MemoryViewShortArray) this;
            short sShortValue = ((Number) t2).shortValue();
            IntRange intRange5 = memoryViewShortArray.indices;
            int i10 = intRange5.first;
            int i11 = intRange5.last;
            if (i10 > i11) {
                return;
            }
            while (true) {
                short[] sArr = memoryViewShortArray.data;
                sArr[i10] = (short) (sArr[i10] / sShortValue);
                if (i10 == i11) {
                    return;
                } else {
                    i10++;
                }
            }
        } else if ((this instanceof MemoryViewByteArray) && (t2 instanceof Byte)) {
            MemoryViewByteArray memoryViewByteArray = (MemoryViewByteArray) this;
            byte bByteValue = ((Number) t2).byteValue();
            IntRange intRange6 = memoryViewByteArray.indices;
            int i12 = intRange6.first;
            int i13 = intRange6.last;
            if (i12 > i13) {
                return;
            }
            while (true) {
                byte[] bArr = memoryViewByteArray.data;
                bArr[i12] = (byte) (bArr[i12] / bByteValue);
                if (i12 == i13) {
                    return;
                } else {
                    i12++;
                }
            }
        } else {
            if (!(this instanceof MemoryViewComplexFloatArray) || !(t2 instanceof ComplexFloat)) {
                if ((this instanceof MemoryViewComplexDoubleArray) && (t2 instanceof ComplexDouble)) {
                    ((MemoryViewComplexDoubleArray) this).divAssign2((ComplexDouble) t2);
                    return;
                }
                return;
            }
            MemoryViewComplexFloatArray memoryViewComplexFloatArray = (MemoryViewComplexFloatArray) this;
            long j2 = ((ComplexFloat) t2).number;
            IntRange intRange7 = memoryViewComplexFloatArray.indices;
            int i14 = intRange7.first;
            int i15 = intRange7.last;
            if (i14 > i15) {
                return;
            }
            while (true) {
                ComplexFloatArray complexFloatArray = memoryViewComplexFloatArray.data;
                complexFloatArray.m23176set5DwCmTc(i14, ComplexFloat.m23138divfnP64b4(complexFloatArray.m23175get2W_mZXY(i14), j2));
                if (i14 == i15) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }

    public byte[] getByteArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public ComplexDoubleArray getComplexDoubleArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public ComplexFloatArray getComplexFloatArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public double[] getDoubleArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public float[] getFloatArray() {
        throw new UnsupportedOperationException();
    }

    public abstract IntRange getIndices();

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public int[] getIntArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView
    public long[] getLongArray() {
        throw new UnsupportedOperationException();
    }

    public short[] getShortArray() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.ImmutableMemoryView, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void minusAssign(T t2) {
        if ((this instanceof MemoryViewFloatArray) && (t2 instanceof Float)) {
            MemoryViewFloatArray memoryViewFloatArray = (MemoryViewFloatArray) this;
            float fFloatValue = ((Number) t2).floatValue();
            IntRange intRange = memoryViewFloatArray.indices;
            int i2 = intRange.first;
            int i3 = intRange.last;
            if (i2 > i3) {
                return;
            }
            while (true) {
                float[] fArr = memoryViewFloatArray.data;
                fArr[i2] = fArr[i2] - fFloatValue;
                if (i2 == i3) {
                    return;
                } else {
                    i2++;
                }
            }
        } else if ((this instanceof MemoryViewIntArray) && (t2 instanceof Integer)) {
            MemoryViewIntArray memoryViewIntArray = (MemoryViewIntArray) this;
            int iIntValue = ((Number) t2).intValue();
            IntRange intRange2 = memoryViewIntArray.indices;
            int i4 = intRange2.first;
            int i5 = intRange2.last;
            if (i4 > i5) {
                return;
            }
            while (true) {
                int[] iArr = memoryViewIntArray.data;
                iArr[i4] = iArr[i4] - iIntValue;
                if (i4 == i5) {
                    return;
                } else {
                    i4++;
                }
            }
        } else if ((this instanceof MemoryViewDoubleArray) && (t2 instanceof Double)) {
            MemoryViewDoubleArray memoryViewDoubleArray = (MemoryViewDoubleArray) this;
            double dDoubleValue = ((Number) t2).doubleValue();
            IntRange intRange3 = memoryViewDoubleArray.indices;
            int i6 = intRange3.first;
            int i7 = intRange3.last;
            if (i6 > i7) {
                return;
            }
            while (true) {
                double[] dArr = memoryViewDoubleArray.data;
                dArr[i6] = dArr[i6] - dDoubleValue;
                if (i6 == i7) {
                    return;
                } else {
                    i6++;
                }
            }
        } else if ((this instanceof MemoryViewLongArray) && (t2 instanceof Long)) {
            MemoryViewLongArray memoryViewLongArray = (MemoryViewLongArray) this;
            long jLongValue = ((Number) t2).longValue();
            IntRange intRange4 = memoryViewLongArray.indices;
            int i8 = intRange4.first;
            int i9 = intRange4.last;
            if (i8 > i9) {
                return;
            }
            while (true) {
                long[] jArr = memoryViewLongArray.data;
                jArr[i8] = jArr[i8] - jLongValue;
                if (i8 == i9) {
                    return;
                } else {
                    i8++;
                }
            }
        } else if ((this instanceof MemoryViewShortArray) && (t2 instanceof Short)) {
            MemoryViewShortArray memoryViewShortArray = (MemoryViewShortArray) this;
            short sShortValue = ((Number) t2).shortValue();
            IntRange intRange5 = memoryViewShortArray.indices;
            int i10 = intRange5.first;
            int i11 = intRange5.last;
            if (i10 > i11) {
                return;
            }
            while (true) {
                short[] sArr = memoryViewShortArray.data;
                sArr[i10] = (short) (sArr[i10] - sShortValue);
                if (i10 == i11) {
                    return;
                } else {
                    i10++;
                }
            }
        } else if ((this instanceof MemoryViewByteArray) && (t2 instanceof Byte)) {
            MemoryViewByteArray memoryViewByteArray = (MemoryViewByteArray) this;
            byte bByteValue = ((Number) t2).byteValue();
            IntRange intRange6 = memoryViewByteArray.indices;
            int i12 = intRange6.first;
            int i13 = intRange6.last;
            if (i12 > i13) {
                return;
            }
            while (true) {
                byte[] bArr = memoryViewByteArray.data;
                bArr[i12] = (byte) (bArr[i12] - bByteValue);
                if (i12 == i13) {
                    return;
                } else {
                    i12++;
                }
            }
        } else {
            if (!(this instanceof MemoryViewComplexFloatArray) || !(t2 instanceof ComplexFloat)) {
                if ((this instanceof MemoryViewComplexDoubleArray) && (t2 instanceof ComplexDouble)) {
                    ((MemoryViewComplexDoubleArray) this).minusAssign2((ComplexDouble) t2);
                    return;
                }
                return;
            }
            MemoryViewComplexFloatArray memoryViewComplexFloatArray = (MemoryViewComplexFloatArray) this;
            long j2 = ((ComplexFloat) t2).number;
            IntRange intRange7 = memoryViewComplexFloatArray.indices;
            int i14 = intRange7.first;
            int i15 = intRange7.last;
            if (i14 > i15) {
                return;
            }
            while (true) {
                ComplexFloatArray complexFloatArray = memoryViewComplexFloatArray.data;
                complexFloatArray.m23176set5DwCmTc(i14, ComplexFloat.m23153minusfnP64b4(complexFloatArray.m23175get2W_mZXY(i14), j2));
                if (i14 == i15) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void plusAssign(T t2) {
        if ((this instanceof MemoryViewFloatArray) && (t2 instanceof Float)) {
            MemoryViewFloatArray memoryViewFloatArray = (MemoryViewFloatArray) this;
            float fFloatValue = ((Number) t2).floatValue();
            IntRange intRange = memoryViewFloatArray.indices;
            int i2 = intRange.first;
            int i3 = intRange.last;
            if (i2 > i3) {
                return;
            }
            while (true) {
                float[] fArr = memoryViewFloatArray.data;
                fArr[i2] = fArr[i2] + fFloatValue;
                if (i2 == i3) {
                    return;
                } else {
                    i2++;
                }
            }
        } else if ((this instanceof MemoryViewIntArray) && (t2 instanceof Integer)) {
            MemoryViewIntArray memoryViewIntArray = (MemoryViewIntArray) this;
            int iIntValue = ((Number) t2).intValue();
            IntRange intRange2 = memoryViewIntArray.indices;
            int i4 = intRange2.first;
            int i5 = intRange2.last;
            if (i4 > i5) {
                return;
            }
            while (true) {
                int[] iArr = memoryViewIntArray.data;
                iArr[i4] = iArr[i4] + iIntValue;
                if (i4 == i5) {
                    return;
                } else {
                    i4++;
                }
            }
        } else if ((this instanceof MemoryViewDoubleArray) && (t2 instanceof Double)) {
            MemoryViewDoubleArray memoryViewDoubleArray = (MemoryViewDoubleArray) this;
            double dDoubleValue = ((Number) t2).doubleValue();
            IntRange intRange3 = memoryViewDoubleArray.indices;
            int i6 = intRange3.first;
            int i7 = intRange3.last;
            if (i6 > i7) {
                return;
            }
            while (true) {
                double[] dArr = memoryViewDoubleArray.data;
                dArr[i6] = dArr[i6] + dDoubleValue;
                if (i6 == i7) {
                    return;
                } else {
                    i6++;
                }
            }
        } else if ((this instanceof MemoryViewLongArray) && (t2 instanceof Long)) {
            MemoryViewLongArray memoryViewLongArray = (MemoryViewLongArray) this;
            long jLongValue = ((Number) t2).longValue();
            IntRange intRange4 = memoryViewLongArray.indices;
            int i8 = intRange4.first;
            int i9 = intRange4.last;
            if (i8 > i9) {
                return;
            }
            while (true) {
                long[] jArr = memoryViewLongArray.data;
                jArr[i8] = jArr[i8] + jLongValue;
                if (i8 == i9) {
                    return;
                } else {
                    i8++;
                }
            }
        } else if ((this instanceof MemoryViewShortArray) && (t2 instanceof Short)) {
            MemoryViewShortArray memoryViewShortArray = (MemoryViewShortArray) this;
            short sShortValue = ((Number) t2).shortValue();
            IntRange intRange5 = memoryViewShortArray.indices;
            int i10 = intRange5.first;
            int i11 = intRange5.last;
            if (i10 > i11) {
                return;
            }
            while (true) {
                short[] sArr = memoryViewShortArray.data;
                sArr[i10] = (short) (sArr[i10] + sShortValue);
                if (i10 == i11) {
                    return;
                } else {
                    i10++;
                }
            }
        } else if ((this instanceof MemoryViewByteArray) && (t2 instanceof Byte)) {
            MemoryViewByteArray memoryViewByteArray = (MemoryViewByteArray) this;
            byte bByteValue = ((Number) t2).byteValue();
            IntRange intRange6 = memoryViewByteArray.indices;
            int i12 = intRange6.first;
            int i13 = intRange6.last;
            if (i12 > i13) {
                return;
            }
            while (true) {
                byte[] bArr = memoryViewByteArray.data;
                bArr[i12] = (byte) (bArr[i12] + bByteValue);
                if (i12 == i13) {
                    return;
                } else {
                    i12++;
                }
            }
        } else {
            if (!(this instanceof MemoryViewComplexFloatArray) || !(t2 instanceof ComplexFloat)) {
                if ((this instanceof MemoryViewComplexDoubleArray) && (t2 instanceof ComplexDouble)) {
                    ((MemoryViewComplexDoubleArray) this).plusAssign2((ComplexDouble) t2);
                    return;
                }
                return;
            }
            MemoryViewComplexFloatArray memoryViewComplexFloatArray = (MemoryViewComplexFloatArray) this;
            long j2 = ((ComplexFloat) t2).number;
            IntRange intRange7 = memoryViewComplexFloatArray.indices;
            int i14 = intRange7.first;
            int i15 = intRange7.last;
            if (i14 > i15) {
                return;
            }
            while (true) {
                ComplexFloatArray complexFloatArray = memoryViewComplexFloatArray.data;
                complexFloatArray.m23176set5DwCmTc(i14, ComplexFloat.m23161plusfnP64b4(complexFloatArray.m23175get2W_mZXY(i14), j2));
                if (i14 == i15) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }

    public abstract void set(int i2, T t2);

    /* JADX WARN: Multi-variable type inference failed */
    public void timesAssign(T t2) {
        if ((this instanceof MemoryViewFloatArray) && (t2 instanceof Float)) {
            MemoryViewFloatArray memoryViewFloatArray = (MemoryViewFloatArray) this;
            float fFloatValue = ((Number) t2).floatValue();
            IntRange intRange = memoryViewFloatArray.indices;
            int i2 = intRange.first;
            int i3 = intRange.last;
            if (i2 > i3) {
                return;
            }
            while (true) {
                float[] fArr = memoryViewFloatArray.data;
                fArr[i2] = fArr[i2] * fFloatValue;
                if (i2 == i3) {
                    return;
                } else {
                    i2++;
                }
            }
        } else if ((this instanceof MemoryViewIntArray) && (t2 instanceof Integer)) {
            MemoryViewIntArray memoryViewIntArray = (MemoryViewIntArray) this;
            int iIntValue = ((Number) t2).intValue();
            IntRange intRange2 = memoryViewIntArray.indices;
            int i4 = intRange2.first;
            int i5 = intRange2.last;
            if (i4 > i5) {
                return;
            }
            while (true) {
                int[] iArr = memoryViewIntArray.data;
                iArr[i4] = iArr[i4] * iIntValue;
                if (i4 == i5) {
                    return;
                } else {
                    i4++;
                }
            }
        } else if ((this instanceof MemoryViewDoubleArray) && (t2 instanceof Double)) {
            MemoryViewDoubleArray memoryViewDoubleArray = (MemoryViewDoubleArray) this;
            double dDoubleValue = ((Number) t2).doubleValue();
            IntRange intRange3 = memoryViewDoubleArray.indices;
            int i6 = intRange3.first;
            int i7 = intRange3.last;
            if (i6 > i7) {
                return;
            }
            while (true) {
                double[] dArr = memoryViewDoubleArray.data;
                dArr[i6] = dArr[i6] * dDoubleValue;
                if (i6 == i7) {
                    return;
                } else {
                    i6++;
                }
            }
        } else if ((this instanceof MemoryViewLongArray) && (t2 instanceof Long)) {
            MemoryViewLongArray memoryViewLongArray = (MemoryViewLongArray) this;
            long jLongValue = ((Number) t2).longValue();
            IntRange intRange4 = memoryViewLongArray.indices;
            int i8 = intRange4.first;
            int i9 = intRange4.last;
            if (i8 > i9) {
                return;
            }
            while (true) {
                long[] jArr = memoryViewLongArray.data;
                jArr[i8] = jArr[i8] * jLongValue;
                if (i8 == i9) {
                    return;
                } else {
                    i8++;
                }
            }
        } else if ((this instanceof MemoryViewShortArray) && (t2 instanceof Short)) {
            MemoryViewShortArray memoryViewShortArray = (MemoryViewShortArray) this;
            short sShortValue = ((Number) t2).shortValue();
            IntRange intRange5 = memoryViewShortArray.indices;
            int i10 = intRange5.first;
            int i11 = intRange5.last;
            if (i10 > i11) {
                return;
            }
            while (true) {
                short[] sArr = memoryViewShortArray.data;
                sArr[i10] = (short) (sArr[i10] * sShortValue);
                if (i10 == i11) {
                    return;
                } else {
                    i10++;
                }
            }
        } else if ((this instanceof MemoryViewByteArray) && (t2 instanceof Byte)) {
            MemoryViewByteArray memoryViewByteArray = (MemoryViewByteArray) this;
            byte bByteValue = ((Number) t2).byteValue();
            IntRange intRange6 = memoryViewByteArray.indices;
            int i12 = intRange6.first;
            int i13 = intRange6.last;
            if (i12 > i13) {
                return;
            }
            while (true) {
                byte[] bArr = memoryViewByteArray.data;
                bArr[i12] = (byte) (bArr[i12] * bByteValue);
                if (i12 == i13) {
                    return;
                } else {
                    i12++;
                }
            }
        } else {
            if (!(this instanceof MemoryViewComplexFloatArray) || !(t2 instanceof ComplexFloat)) {
                if ((this instanceof MemoryViewComplexDoubleArray) && (t2 instanceof ComplexDouble)) {
                    ((MemoryViewComplexDoubleArray) this).timesAssign2((ComplexDouble) t2);
                    return;
                }
                return;
            }
            MemoryViewComplexFloatArray memoryViewComplexFloatArray = (MemoryViewComplexFloatArray) this;
            long j2 = ((ComplexFloat) t2).number;
            IntRange intRange7 = memoryViewComplexFloatArray.indices;
            int i14 = intRange7.first;
            int i15 = intRange7.last;
            if (i14 > i15) {
                return;
            }
            while (true) {
                ComplexFloatArray complexFloatArray = memoryViewComplexFloatArray.data;
                complexFloatArray.m23176set5DwCmTc(i14, ComplexFloat.m23169timesfnP64b4(complexFloatArray.m23175get2W_mZXY(i14), j2));
                if (i14 == i15) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }
}
