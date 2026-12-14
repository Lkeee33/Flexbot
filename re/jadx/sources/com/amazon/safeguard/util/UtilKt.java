package com.amazon.safeguard.util;

import kotlin.Metadata;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"convertMPStoMPH", "", "convertMPHtoMPS", "rounded", "numberOfDecimalPlaces", "", "util-public.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UtilKt {
    public static final double convertMPHtoMPS(double d2) {
        return d2 * 0.44704d;
    }

    public static final double convertMPStoMPH(double d2) {
        return d2 * 2.237d;
    }

    public static final double rounded(double d2, int i2) {
        double dPow = Math.pow(10.0d, i2);
        return ((double) MathKt__MathJVMKt.roundToInt(d2 * dPow)) / dPow;
    }
}
