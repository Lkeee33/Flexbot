package org.maplibre.geojson.utils;

/* JADX INFO: loaded from: classes21.dex */
public class GeoJsonUtils {
    private static long MAX_DOUBLE_TO_ROUND = (long) (9.223372036854776E18d / 1.0E7d);
    private static double ROUND_PRECISION = 1.0E7d;

    public static double trim(double d2) {
        long j2 = MAX_DOUBLE_TO_ROUND;
        return (d2 > ((double) j2) || d2 < ((double) (-j2))) ? d2 : Math.round(d2 * ROUND_PRECISION) / ROUND_PRECISION;
    }
}
