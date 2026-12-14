package com.google.mlkit.vision.barcode.common.internal;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning-common@@17.0.0 */
/* JADX INFO: loaded from: classes15.dex */
public interface BarcodeSource {
    @Nullable
    Rect getBoundingBox();

    @Nullable
    Point[] getCornerPoints();

    int getFormat();

    @Nullable
    String getRawValue();

    int getValueType();
}
