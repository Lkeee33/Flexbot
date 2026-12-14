package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import com.scandit.datacapture.core.common.geometry.Size2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PointWithUnitExtensionsKt {
    public static final Point toPixels(PointWithUnit pointWithUnit, Size2 scale, float f2) {
        Intrinsics.checkNotNullParameter(pointWithUnit, "<this>");
        Intrinsics.checkNotNullParameter(scale, "scale");
        FloatWithUnit x2 = pointWithUnit.getX();
        Intrinsics.checkNotNullExpressionValue(x2, "getX(...)");
        float pixels = FloatWithUnitExtensionsKt.toPixels(x2, scale.getWidth(), f2);
        FloatWithUnit y2 = pointWithUnit.getY();
        Intrinsics.checkNotNullExpressionValue(y2, "getY(...)");
        return new Point(pixels, FloatWithUnitExtensionsKt.toPixels(y2, scale.getHeight(), f2));
    }
}
