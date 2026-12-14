package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexDouble.jvm.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ComplexDouble_jvmKt {
    public static final ComplexDouble ComplexDouble(double d2, double d3) {
        return (fitsInFloat(d2) && fitsInFloat(d3)) ? ComplexDouble32.m23075boximpl(ComplexDouble32.m23079constructorimpl(d2, d3)) : new ComplexDouble64(d2, d3);
    }

    public static final ComplexDouble ComplexDouble(Number re, Number im) {
        Intrinsics.checkNotNullParameter(re, "re");
        Intrinsics.checkNotNullParameter(im, "im");
        return ComplexDouble(re.doubleValue(), im.doubleValue());
    }

    private static final boolean fitsInFloat(double d2) {
        return ((double) ((float) d2)) == d2;
    }
}
