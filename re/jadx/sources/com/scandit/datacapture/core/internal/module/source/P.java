package com.scandit.datacapture.core.internal.module.source;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f6442b;

    static {
        int[] iArr = new int[NativeCameraApi.values().length];
        try {
            iArr[NativeCameraApi.CAMERA1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeCameraApi.CAMERA2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f6441a = iArr;
        int[] iArr2 = new int[NativePreferredFrameRateRange.values().length];
        try {
            iArr2[NativePreferredFrameRateRange.HIGHEST_WIDEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[NativePreferredFrameRateRange.HIGHEST_NARROWEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f6442b = iArr2;
    }
}
