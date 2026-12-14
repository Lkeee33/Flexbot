package com.amazon.lmmaps.poisearch;

import kotlin.Metadata;

/* JADX INFO: compiled from: GeolocationDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"normalizedLongitude", "", "getNormalizedLongitude", "(D)D", "LMMapsPoiSearch-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GeolocationDataTypesKt {
    public static final double getNormalizedLongitude(double d2) {
        while (d2 < -180.0d) {
            d2 += (double) 360;
        }
        while (d2 > 180.0d) {
            d2 -= (double) 360;
        }
        return d2;
    }
}
