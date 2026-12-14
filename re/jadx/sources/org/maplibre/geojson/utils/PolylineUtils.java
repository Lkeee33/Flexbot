package org.maplibre.geojson.utils;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.geojson.Point;

/* JADX INFO: loaded from: classes21.dex */
public final class PolylineUtils {
    private static final boolean SIMPLIFY_DEFAULT_HIGHEST_QUALITY = false;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE = 1.0d;

    private PolylineUtils() {
    }

    @NonNull
    public static List<Point> decode(@NonNull String str, int i2) {
        int i3;
        int i4;
        int length = str.length();
        double dPow = Math.pow(10.0d, i2);
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            int i8 = 1;
            int i9 = 0;
            int i10 = 1;
            while (true) {
                i3 = i5 + 1;
                int iCharAt = str.charAt(i5) - '@';
                i10 += iCharAt << i9;
                i9 += 5;
                if (iCharAt < 31) {
                    break;
                }
                i5 = i3;
            }
            int i11 = ((i10 & 1) != 0 ? ~(i10 >> 1) : i10 >> 1) + i6;
            int i12 = 0;
            while (true) {
                i4 = i3 + 1;
                int iCharAt2 = str.charAt(i3) - '@';
                i8 += iCharAt2 << i12;
                i12 += 5;
                if (iCharAt2 < 31) {
                    break;
                }
                i3 = i4;
            }
            i7 += (i8 & 1) != 0 ? ~(i8 >> 1) : i8 >> 1;
            arrayList.add(Point.fromLngLat(((double) i7) / dPow, ((double) i11) / dPow));
            i6 = i11;
            i5 = i4;
        }
        return arrayList;
    }

    @NonNull
    public static String encode(@NonNull List<Point> list, int i2) {
        StringBuilder sb = new StringBuilder();
        double dPow = Math.pow(10.0d, i2);
        long j2 = 0;
        long j3 = 0;
        for (Point point : list) {
            long jRound = Math.round(point.latitude() * dPow);
            long jRound2 = Math.round(point.longitude() * dPow);
            encode(jRound - j2, sb);
            encode(jRound2 - j3, sb);
            j2 = jRound;
            j3 = jRound2;
        }
        return sb.toString();
    }

    private static void encode(long j2, StringBuilder sb) {
        long j3 = j2 << 1;
        if (j2 < 0) {
            j3 = ~j3;
        }
        while (j3 >= 32) {
            sb.append(Character.toChars((int) ((32 | (31 & j3)) + 63)));
            j3 >>= 5;
        }
        sb.append(Character.toChars((int) (j3 + 63)));
    }

    private static double getSqDist(Point point, Point point2) {
        double dLongitude = point.longitude() - point2.longitude();
        double dLatitude = point.latitude() - point2.latitude();
        return (dLatitude * dLatitude) + (dLongitude * dLongitude);
    }

    private static double getSqSegDist(Point point, Point point2, Point point3) {
        double dLongitude = point2.longitude();
        double dLatitude = point2.latitude();
        double dLongitude2 = point3.longitude() - dLongitude;
        double dLatitude2 = point3.latitude() - dLatitude;
        if (dLongitude2 != 0.0d || dLatitude2 != 0.0d) {
            double dLatitude3 = (((point.latitude() - dLatitude) * dLatitude2) + ((point.longitude() - dLongitude) * dLongitude2)) / ((dLatitude2 * dLatitude2) + (dLongitude2 * dLongitude2));
            if (dLatitude3 > 1.0d) {
                dLongitude = point3.longitude();
                dLatitude = point3.latitude();
            } else if (dLatitude3 > 0.0d) {
                dLongitude += dLongitude2 * dLatitude3;
                dLatitude += dLatitude2 * dLatitude3;
            }
        }
        double dLongitude3 = point.longitude() - dLongitude;
        double dLatitude4 = point.latitude() - dLatitude;
        return (dLatitude4 * dLatitude4) + (dLongitude3 * dLongitude3);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list) {
        return simplify(list, 1.0d, false);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, double d2) {
        return simplify(list, d2, false);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, double d2, boolean z2) {
        if (list.size() <= 2) {
            return list;
        }
        double d3 = d2 * d2;
        if (!z2) {
            list = simplifyRadialDist(list, d3);
        }
        return simplifyDouglasPeucker(list, d3);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, boolean z2) {
        return simplify(list, 1.0d, z2);
    }

    private static List<Point> simplifyDouglasPeucker(List<Point> list, double d2) {
        int size = list.size() - 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        arrayList.addAll(simplifyDpStep(list, 0, size, d2, arrayList));
        arrayList.add(list.get(size));
        return arrayList;
    }

    private static List<Point> simplifyDpStep(List<Point> list, int i2, int i3, double d2, List<Point> list2) {
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        double d3 = d2;
        for (int i5 = i2 + 1; i5 < i3; i5++) {
            double sqSegDist = getSqSegDist(list.get(i5), list.get(i2), list.get(i3));
            if (sqSegDist > d3) {
                i4 = i5;
                d3 = sqSegDist;
            }
        }
        if (d3 > d2) {
            if (i4 - i2 > 1) {
                arrayList.addAll(simplifyDpStep(list, i2, i4, d2, list2));
            }
            arrayList.add(list.get(i4));
            if (i3 - i4 > 1) {
                arrayList.addAll(simplifyDpStep(list, i4, i3, d2, list2));
            }
        }
        return arrayList;
    }

    private static List<Point> simplifyRadialDist(List<Point> list, double d2) {
        Point point = list.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(point);
        int size = list.size();
        Point point2 = null;
        for (int i2 = 1; i2 < size; i2++) {
            point2 = list.get(i2);
            if (getSqDist(point2, point) > d2) {
                arrayList.add(point2);
                point = point2;
            }
        }
        if (!point.equals(point2)) {
            arrayList.add(point2);
        }
        return arrayList;
    }
}
