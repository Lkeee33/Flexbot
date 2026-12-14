package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Hct {
    public int argb;
    public double chroma;
    public double hue;
    public double tone;

    public Hct(int i2) {
        setInternalState(i2);
    }

    public static Hct from(double d2, double d3, double d4) {
        return new Hct(HctSolver.solveToInt(d2, d3, d4));
    }

    public static Hct fromInt(int i2) {
        return new Hct(i2);
    }

    public final void setInternalState(int i2) {
        this.argb = i2;
        Cam16 cam16FromInt = Cam16.fromInt(i2);
        this.hue = cam16FromInt.hue;
        this.chroma = cam16FromInt.chroma;
        this.tone = ColorUtils.lstarFromArgb(i2);
    }
}
