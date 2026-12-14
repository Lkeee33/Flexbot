package com.scandit.datacapture.core.common.geometry;

import com.scandit.datacapture.core.internal.module.serialization.NativeStructSerializer;
import com.scandit.datacapture.core.internal.sdk.common.geometry.Vector;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PointUtilsKt {
    public static final Point rotatedByVector(Point point, Point pivot, Vector vector) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(pivot, "pivot");
        Intrinsics.checkNotNullParameter(vector, "vector");
        Vector vectorNormalized = vector.normalized();
        float f2 = vectorNormalized.f7004b;
        float f3 = vectorNormalized.f7003a;
        float f4 = point.f5871x;
        float f5 = pivot.f5871x;
        float f6 = f4 - f5;
        float f7 = point.f5872y;
        float f8 = pivot.f5872y;
        float f9 = f7 - f8;
        return new Point(((f6 * f3) - (f9 * f2)) + f5, (f9 * f3) + (f6 * f2) + f8);
    }

    public static final Point rotatedDegrees(Point point, Point pivot, int i2) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(pivot, "pivot");
        double radians = Math.toRadians(i2);
        double dSin = Math.sin(radians);
        double dCos = Math.cos(radians);
        float f2 = point.f5871x;
        float f3 = pivot.f5871x;
        double d2 = f2 - f3;
        float f4 = point.f5872y;
        float f5 = pivot.f5872y;
        double d3 = f4 - f5;
        return new Point((float) (((dCos * d2) - (dSin * d3)) + ((double) f3)), (float) ((dCos * d3) + (dSin * d2) + ((double) f5)));
    }

    public static final Point rotatedRadians(Point point, Point pivot, double d2) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(pivot, "pivot");
        double dSin = Math.sin(d2);
        double dCos = Math.cos(d2);
        float f2 = point.f5871x;
        float f3 = pivot.f5871x;
        double d3 = f2 - f3;
        float f4 = point.f5872y;
        float f5 = pivot.f5872y;
        double d4 = f4 - f5;
        return new Point((float) (((d3 * dCos) - (d4 * dSin)) + ((double) f3)), (float) ((d4 * dCos) + (d3 * dSin) + ((double) f5)));
    }

    public static final Point scaled(Point point, float f2) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        return new Point(point.f5871x * f2, point.f5872y * f2);
    }

    public static final /* synthetic */ String toJson(Point point) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        String strPointToJson = NativeStructSerializer.pointToJson(point);
        Intrinsics.checkNotNullExpressionValue(strPointToJson, "pointToJson(...)");
        return strPointToJson;
    }
}
