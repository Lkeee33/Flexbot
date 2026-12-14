package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SegmentKt {
    public static final Point intersectionWithLineOf(Segment segment, Segment other) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        float f2 = segment.f7000f;
        Point point = segment.f6999b;
        Point point2 = segment.f6998a;
        float f3 = other.f7000f;
        Point point3 = other.f6999b;
        Point point4 = other.f6998a;
        if (f2 == f3) {
            return null;
        }
        float x2 = point2.getX();
        float y2 = point2.getY();
        float x3 = point.getX();
        float y3 = point.getY();
        float x4 = point4.getX();
        float y4 = point4.getY();
        float x5 = point3.getX();
        float y5 = point3.getY() - y4;
        float f4 = x3 - x2;
        float f5 = x5 - x4;
        float f6 = y3 - y2;
        float f7 = (y5 * f4) - (f5 * f6);
        if (f7 == 0.0f) {
            return null;
        }
        float f8 = (((y2 - y4) * f5) - ((x2 - x4) * y5)) / f7;
        return new Point((f4 * f8) + x2, (f8 * f6) + y2);
    }

    public static final Segment moveAlongNormal(Segment segment, float f2) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        Point point = segment.f6999b;
        float x2 = point.getX();
        Point point2 = segment.f6998a;
        Vector vectorNormalized = new Vector(x2 - point2.getX(), point.getY() - point2.getY()).normalized();
        float f3 = vectorNormalized.f7004b;
        float f4 = f3 * f2;
        float f5 = (-vectorNormalized.f7003a) * f2;
        Point point3 = new Point(point2.getX() + f4, point2.getY() + f5);
        Point point4 = segment.f6999b;
        return new Segment(point3, new Point(point4.getX() + f4, point4.getY() + f5));
    }
}
