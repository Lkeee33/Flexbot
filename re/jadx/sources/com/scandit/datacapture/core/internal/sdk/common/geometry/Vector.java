package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Vector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7005c;

    public Vector(float f2, float f3) {
        this.f7003a = f2;
        this.f7004b = f3;
        this.f7005c = (float) Math.sqrt((f3 * f3) + (f2 * f2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vector(Point a2, Point b2) {
        this(b2.getX() - a2.getX(), b2.getY() - a2.getY());
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
    }

    public final Vector normalized() {
        float f2 = this.f7003a;
        float f3 = this.f7005c;
        return new Vector(f2 / f3, this.f7004b / f3);
    }
}
