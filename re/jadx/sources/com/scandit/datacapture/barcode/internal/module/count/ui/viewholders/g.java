package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountScreenRatioForUi;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4856a;

    static {
        int[] iArr = new int[BarcodeCountScreenRatioForUi.values().length];
        try {
            iArr[BarcodeCountScreenRatioForUi.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BarcodeCountScreenRatioForUi.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BarcodeCountScreenRatioForUi.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f4856a = iArr;
    }
}
