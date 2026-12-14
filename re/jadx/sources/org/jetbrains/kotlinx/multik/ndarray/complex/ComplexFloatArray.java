package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexFloatArray;", "", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ComplexFloatArray {
    public final int _size;
    public final float[] data;
    public final int size;

    public ComplexFloatArray() {
        this(0);
    }

    public ComplexFloatArray(int i2) {
        this.size = i2;
        int i3 = i2 * 2;
        this._size = i3;
        this.data = new float[i3];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComplexFloatArray(int i2, Function1<? super Integer, ComplexFloat> init) {
        this(i2);
        Intrinsics.checkNotNullParameter(init, "init");
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = init.invoke(Integer.valueOf(i3)).number;
            float fM23126component1impl = ComplexFloat.m23126component1impl(j2);
            float fM23127component2impl = ComplexFloat.m23127component2impl(j2);
            int i4 = i3 * 2;
            float[] fArr = this.data;
            fArr[i4] = fM23126component1impl;
            fArr[i4 + 1] = fM23127component2impl;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComplexFloatArray) {
            return _ComplexArraysKt.contentEquals(this, (ComplexFloatArray) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: get-2W_mZXY, reason: not valid java name */
    public final long m23175get2W_mZXY(int i2) {
        ComplexArraysKt.checkElementIndex(i2, this.size);
        int i3 = i2 << 1;
        float[] fArr = this.data;
        return ComplexFloat.m23129constructorimpl(fArr[i3], fArr[i3 + 1]);
    }

    public final int hashCode() {
        return _ComplexArraysKt.contentHashCode(this);
    }

    /* JADX INFO: renamed from: set-5DwCmTc, reason: not valid java name */
    public final void m23176set5DwCmTc(int i2, long j2) {
        ComplexArraysKt.checkElementIndex(i2, this.size);
        int i3 = i2 << 1;
        float fM23145getReimpl = ComplexFloat.m23145getReimpl(j2);
        float[] fArr = this.data;
        fArr[i3] = fM23145getReimpl;
        fArr[i3 + 1] = ComplexFloat.m23144getImimpl(j2);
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
            float[] fArr = this.data;
            sb2.append(fArr[i3]);
            sb2.append(" + ");
            sb2.append(fArr[i3 + 1]);
            sb2.append('i');
            sb.append(sb2.toString());
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
