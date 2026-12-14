package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexDoubleArray;", "", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ComplexDoubleArray {
    public final int _size;
    public final double[] data;
    public final int size;

    public ComplexDoubleArray() {
        this(0);
    }

    public ComplexDoubleArray(int i2) {
        this.size = i2;
        int i3 = i2 * 2;
        this._size = i3;
        this.data = new double[i3];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComplexDoubleArray(int i2, Function1<? super Integer, ? extends ComplexDouble> init) {
        this(i2);
        Intrinsics.checkNotNullParameter(init, "init");
        for (int i3 = 0; i3 < i2; i3++) {
            ComplexDouble complexDoubleInvoke = init.invoke(Integer.valueOf(i3));
            double dComponent1 = complexDoubleInvoke.component1();
            double dComponent2 = complexDoubleInvoke.component2();
            int i4 = i3 * 2;
            double[] dArr = this.data;
            dArr[i4] = dComponent1;
            dArr[i4 + 1] = dComponent2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComplexDoubleArray) {
            return _ComplexArraysKt.contentEquals(this, (ComplexDoubleArray) obj);
        }
        return false;
    }

    public final ComplexDouble get(int i2) {
        ComplexArraysKt.checkElementIndex(i2, this.size);
        int i3 = i2 << 1;
        double[] dArr = this.data;
        return ComplexDouble_jvmKt.ComplexDouble(dArr[i3], dArr[i3 + 1]);
    }

    public final int hashCode() {
        return _ComplexArraysKt.contentHashCode(this);
    }

    public final void set(ComplexDouble value, int i2) {
        Intrinsics.checkNotNullParameter(value, "value");
        ComplexArraysKt.checkElementIndex(i2, this.size);
        int i3 = i2 << 1;
        double re = value.getRe();
        double[] dArr = this.data;
        dArr[i3] = re;
        dArr[i3 + 1] = value.getIm();
    }

    public final String toString() {
        int i2 = this._size;
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3 += 2) {
            if (i3 > 0) {
                sb.append(", ");
            }
            StringBuilder sb2 = new StringBuilder();
            double[] dArr = this.data;
            sb2.append(dArr[i3]);
            sb2.append(" + ");
            sb2.append(dArr[i3 + 1]);
            sb2.append('i');
            sb.append(sb2.toString());
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
