package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info;

import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4078a;

    static {
        int[] iArr = new int[BarcodeArInfoAnnotationWidthPreset.values().length];
        try {
            iArr[BarcodeArInfoAnnotationWidthPreset.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BarcodeArInfoAnnotationWidthPreset.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BarcodeArInfoAnnotationWidthPreset.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f4078a = iArr;
    }
}
