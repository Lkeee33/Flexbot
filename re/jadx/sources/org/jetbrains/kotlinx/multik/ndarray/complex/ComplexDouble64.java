package org.jetbrains.kotlinx.multik.ndarray.complex;

import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexDouble.jvm.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ComplexDouble64 implements ComplexDouble {
    public final double im;
    public final double re;

    public ComplexDouble64(double d2, double d3) {
        this.re = d2;
        this.im = d3;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double component1() {
        return ComplexDouble.DefaultImpls.component1(this);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double component2() {
        return ComplexDouble.DefaultImpls.component2(this);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble div(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.div(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final boolean eq(ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return equals(other);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComplexDouble) {
            ComplexDouble complexDouble = (ComplexDouble) obj;
            if (this.re == complexDouble.getRe() && this.im == complexDouble.getIm()) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double getIm() {
        return this.im;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double getRe() {
        return this.re;
    }

    public final int hashCode() {
        return Long.hashCode(Double.doubleToLongBits(this.im)) + (Long.hashCode(Double.doubleToLongBits(this.re)) * 31);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble minus(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.minus(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble plus(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.plus(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble times(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.times(this, complexDouble);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.re);
        sb.append("+(");
        return zzbe$$ExternalSyntheticOutline0.m(sb, this.im, ")i");
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble unaryMinus() {
        return ComplexDouble.DefaultImpls.unaryMinus(this);
    }
}
