package com.scandit.datacapture.core.internal.module.source;

import com.scandit.datacapture.core.source.TorchState;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class AbstractC3138b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6633a;

    static {
        int[] iArr = new int[TorchState.values().length];
        try {
            iArr[TorchState.OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TorchState.ON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f6633a = iArr;
    }
}
