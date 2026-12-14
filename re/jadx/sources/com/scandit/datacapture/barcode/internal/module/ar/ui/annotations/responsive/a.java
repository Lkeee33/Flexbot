package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.responsive;

import com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArAnnotationVariation;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4105a;

    static {
        int[] iArr = new int[NativeBarcodeArAnnotationVariation.values().length];
        try {
            iArr[NativeBarcodeArAnnotationVariation.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeBarcodeArAnnotationVariation.CLOSE_UP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NativeBarcodeArAnnotationVariation.FAR_AWAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f4105a = iArr;
    }
}
