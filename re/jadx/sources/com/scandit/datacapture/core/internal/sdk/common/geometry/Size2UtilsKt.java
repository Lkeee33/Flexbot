package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.Size2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class Size2UtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Size2 f7001a = new Size2(0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size2 f7002b = new Size2(1.0f, 1.0f);

    public static final Point getCenter(Size2 size2) {
        Intrinsics.checkNotNullParameter(size2, "<this>");
        float f2 = 2;
        return new Point(size2.getWidth() / f2, size2.getHeight() / f2);
    }

    public static final Size2 getSIZE_2_ONE() {
        return f7002b;
    }

    public static final Size2 getSIZE_2_ZERO() {
        return f7001a;
    }
}
