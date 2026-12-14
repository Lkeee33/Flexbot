package com.scandit.datacapture.barcode.internal.module.spark.ui;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.spark.ui.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3045b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5289a;

    public C3045b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f5289a = scaledTouchSlop * scaledTouchSlop;
    }

    public final EnumC3044a a(PointF start, PointF end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        float f2 = end.x - start.x;
        float f3 = end.y - start.y;
        if ((f3 * f3) + (f2 * f2) < this.f5289a) {
            return EnumC3044a.CLICK;
        }
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f3);
        if (f2 >= 0.0f) {
            if (f3 >= 0.0f) {
                return fAbs >= fAbs2 ? EnumC3044a.DRAG_RIGHT : EnumC3044a.DRAG_DOWN;
            }
            return fAbs >= fAbs2 ? EnumC3044a.DRAG_RIGHT : EnumC3044a.DRAG_UP;
        }
        if (f3 >= 0.0f) {
            return fAbs >= fAbs2 ? EnumC3044a.DRAG_LEFT : EnumC3044a.DRAG_DOWN;
        }
        return fAbs >= fAbs2 ? EnumC3044a.DRAG_LEFT : EnumC3044a.DRAG_UP;
    }
}
