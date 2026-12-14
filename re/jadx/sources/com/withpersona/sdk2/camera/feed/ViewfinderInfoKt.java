package com.withpersona.sdk2.camera.feed;

import android.graphics.Rect;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.withpersona.sdk2.camera.ImageToAnalyze;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewfinderInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ViewfinderInfoKt {
    public static final Rect calculateViewfinderRect(ViewfinderInfo viewfinderInfo, ImageToAnalyze imageToAnalyze) {
        int height;
        int width;
        double dM;
        Intrinsics.checkNotNullParameter(viewfinderInfo, "<this>");
        Intrinsics.checkNotNullParameter(imageToAnalyze, "imageToAnalyze");
        Rect rect = viewfinderInfo.viewport;
        Rect rect2 = viewfinderInfo.region;
        int iWidth = rect.width();
        Rect rect3 = viewfinderInfo.viewport;
        int iHeight = rect3.height();
        if (iWidth == 0 || iHeight == 0) {
            return null;
        }
        if (imageToAnalyze.getRotationDegrees() == 90 || imageToAnalyze.getRotationDegrees() == 270) {
            height = imageToAnalyze.getHeight();
            width = imageToAnalyze.getWidth();
        } else {
            height = imageToAnalyze.getWidth();
            width = imageToAnalyze.getHeight();
        }
        double d2 = height;
        double d3 = iWidth;
        double d4 = d2 / d3;
        double d5 = width;
        double d6 = iHeight;
        double d7 = d5 / d6;
        double dMin = Math.min(d4, d7);
        double dM2 = 0.0d;
        if (d4 > d7) {
            dM2 = CanvasKt$$ExternalSyntheticOutline0.m(d3, dMin, d2, 2.0d);
            dM = 0.0d;
            dMin = dMin;
        } else {
            dM = CanvasKt$$ExternalSyntheticOutline0.m(d6, dMin, d5, 2.0d);
        }
        double d8 = (((double) (rect2.left - rect3.left)) * dMin) + dM2;
        double d9 = (((double) (rect2.top - rect3.top)) * dMin) + dM;
        double dWidth = ((double) rect2.width()) * dMin;
        double dHeight = ((double) rect2.height()) * dMin;
        return (imageToAnalyze.getRotationDegrees() == 90 || imageToAnalyze.getRotationDegrees() == 270) ? new Rect((int) d9, (int) d8, (int) (d9 + dHeight), (int) (d8 + dWidth)) : new Rect((int) d8, (int) d9, (int) (d8 + dWidth), (int) (d9 + dHeight));
    }

    public static final Rect transpose(Rect rect, int i2) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return (i2 == 90 || i2 == 270) ? new Rect(rect.top, rect.left, rect.bottom, rect.right) : rect;
    }
}
