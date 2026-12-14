package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations;

import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationAnchor;
import com.scandit.datacapture.barcode.ar.ui.annotations.statusicon.BarcodeArStatusIconAnnotationAnchor;
import com.scandit.datacapture.core.common.geometry.Anchor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class b {
    public static final /* synthetic */ Anchor a(BarcodeArInfoAnnotationAnchor barcodeArInfoAnnotationAnchor) {
        Intrinsics.checkNotNullParameter(barcodeArInfoAnnotationAnchor, "<this>");
        int i2 = a.f4043a[barcodeArInfoAnnotationAnchor.ordinal()];
        if (i2 == 1) {
            return Anchor.TOP_CENTER;
        }
        if (i2 == 2) {
            return Anchor.BOTTOM_CENTER;
        }
        if (i2 == 3) {
            return Anchor.CENTER_LEFT;
        }
        if (i2 == 4) {
            return Anchor.CENTER_RIGHT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ Anchor a(BarcodeArStatusIconAnnotationAnchor barcodeArStatusIconAnnotationAnchor) {
        Intrinsics.checkNotNullParameter(barcodeArStatusIconAnnotationAnchor, "<this>");
        int i2 = a.f4044b[barcodeArStatusIconAnnotationAnchor.ordinal()];
        if (i2 == 1) {
            return Anchor.TOP_CENTER;
        }
        if (i2 == 2) {
            return Anchor.BOTTOM_CENTER;
        }
        if (i2 == 3) {
            return Anchor.CENTER_LEFT;
        }
        if (i2 == 4) {
            return Anchor.CENTER_RIGHT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
