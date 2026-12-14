package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.common.geometry.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PointExtensionsKt {
    public static final float distance(Point point, Point other) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return (float) Math.sqrt(distanceSquared(point, other));
    }

    public static final float distanceSquared(Point point, Point other) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        float x2 = point.getX() - other.getX();
        float y2 = point.getY() - other.getY();
        return (y2 * y2) + (x2 * x2);
    }

    public static final Point div(Point point, float f2) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        return new Point(point.getX() / f2, point.getY() / f2);
    }

    public static final float dotProductSquared(Point point) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        return (point.getY() * point.getY()) + (point.getX() * point.getX());
    }

    public static final Point minus(Point point, Point other) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new Point(point.getX() - other.getX(), point.getY() - other.getY());
    }

    public static final Point plus(Point point, Point other) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new Point(other.getX() + point.getX(), other.getY() + point.getY());
    }

    public static final Point times(Point point, float f2) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        return new Point(point.getX() * f2, point.getY() * f2);
    }
}
