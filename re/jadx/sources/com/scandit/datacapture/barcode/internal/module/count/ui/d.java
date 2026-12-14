package com.scandit.datacapture.barcode.internal.module.count.ui;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountNotInListStatus;
import com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.M;
import com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.N;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4482a;

    static {
        int[] iArr = new int[NativeBarcodeCountNotInListStatus.values().length];
        try {
            iArr[NativeBarcodeCountNotInListStatus.ACCEPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeBarcodeCountNotInListStatus.REJECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f4482a = iArr;
        int[] iArr2 = new int[M.values().length];
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            M m2 = M.NOT_USING_LIST;
            iArr2[1] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            M m3 = M.NOT_USING_LIST;
            iArr2[2] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr3 = new int[N.values().length];
        try {
            iArr3[0] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            N n2 = N.SCANNED;
            iArr3[1] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            N n3 = N.SCANNED;
            iArr3[2] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
