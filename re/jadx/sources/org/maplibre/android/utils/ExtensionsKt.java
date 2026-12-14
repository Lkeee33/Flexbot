package org.maplibre.android.utils;

import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ExtensionsKt {
    public static final boolean isInfinite(DoubleCompanionObject doubleCompanionObject, double d2) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return Double.isInfinite(d2);
    }

    public static final boolean isInfinite(FloatCompanionObject floatCompanionObject, double d2) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return Double.isInfinite(d2);
    }

    public static final boolean isNaN(DoubleCompanionObject doubleCompanionObject, double d2) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return Double.isNaN(d2);
    }

    public static final boolean isNaN(FloatCompanionObject floatCompanionObject, float f2) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return Float.isNaN(f2);
    }
}
