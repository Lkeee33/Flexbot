package com.scandit.datacapture.core.internal.sdk.extensions;

import com.scandit.datacapture.core.common.geometry.Point;
import com.scandit.datacapture.core.common.geometry.Rect;
import com.scandit.datacapture.core.common.geometry.Size2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: loaded from: classes19.dex */
public final class GraphicsExtensionsKt {
    public static final Rect createSdcRect(float f2, float f3, float f4, float f5) {
        return new Rect(new Point(f2, f3), new Size2(f4 - f2, f5 - f3));
    }

    public static final android.graphics.Rect toGraphicRect(Rect rect, int i2, int i3) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        int i4 = i3 - i2;
        float f2 = i2;
        float f3 = i4;
        android.graphics.Rect rect2 = new android.graphics.Rect(MathKt__MathJVMKt.roundToInt((rect.getOrigin().getX() * f3) + f2), MathKt__MathJVMKt.roundToInt((rect.getOrigin().getY() * f3) + f2), MathKt__MathJVMKt.roundToInt((rect.getSize().getWidth() * f3) + (rect.getOrigin().getX() * f3) + f2), MathKt__MathJVMKt.roundToInt((rect.getSize().getHeight() * f3) + (rect.getOrigin().getY() * f3) + f2));
        rect2.sort();
        return rect2;
    }
}
