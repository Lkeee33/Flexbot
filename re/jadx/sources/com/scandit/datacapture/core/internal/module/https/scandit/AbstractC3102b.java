package com.scandit.datacapture.core.internal.module.https.scandit;

import com.scandit.datacapture.core.internal.module.https.NativeHttpsMethod;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.https.scandit.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class AbstractC3102b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6348a;

    static {
        int[] iArr = new int[NativeHttpsMethod.values().length];
        try {
            iArr[NativeHttpsMethod.GET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NativeHttpsMethod.POST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f6348a = iArr;
    }
}
