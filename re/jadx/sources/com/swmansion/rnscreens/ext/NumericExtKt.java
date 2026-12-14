package com.swmansion.rnscreens.ext;

/* JADX INFO: compiled from: NumericExt.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class NumericExtKt {
    public static final boolean equalWithRespectToEps(float f2, float f3, float f4) {
        return Math.abs(f2 - f3) <= f4;
    }

    public static /* synthetic */ boolean equalWithRespectToEps$default(float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f4 = 1.0E-4f;
        }
        return equalWithRespectToEps(f2, f3, f4);
    }
}
