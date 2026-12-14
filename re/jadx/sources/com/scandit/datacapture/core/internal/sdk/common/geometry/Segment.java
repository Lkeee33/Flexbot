package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.internal.sdk.extensions.PointExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Segment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Point f6998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Point f6999b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7000f;

    public Segment(Point a2, Point b2) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
        this.f6998a = a2;
        this.f6999b = b2;
        PointExtensionsKt.distance(a2, b2);
        this.f7000f = (b2.getY() - a2.getY()) / (b2.getX() - a2.getX());
    }

    public final String toString() {
        return "Segment{A[" + this.f6998a + "] -> B[" + this.f6999b + "]}";
    }
}
