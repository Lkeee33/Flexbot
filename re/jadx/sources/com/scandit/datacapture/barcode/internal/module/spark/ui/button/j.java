package com.scandit.datacapture.barcode.internal.module.spark.ui.button;

import com.scandit.datacapture.core.ui.orientation.DeviceOrientation;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5317a;

    static {
        int[] iArr = new int[DeviceOrientation.values().length];
        try {
            iArr[DeviceOrientation.LANDSCAPE_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f5317a = iArr;
    }
}
