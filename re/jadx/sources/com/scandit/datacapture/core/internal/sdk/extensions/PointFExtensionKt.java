package com.scandit.datacapture.core.internal.sdk.extensions;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class PointFExtensionKt {
    public static final float distance(PointF pointF, PointF other) {
        Intrinsics.checkNotNullParameter(pointF, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        float f2 = pointF.x - other.x;
        float f3 = pointF.y - other.y;
        return (float) Math.sqrt((f3 * f3) + (f2 * f2));
    }
}
