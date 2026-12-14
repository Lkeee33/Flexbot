package com.scandit.datacapture.core.internal.module.source.api2;

import com.scandit.datacapture.core.source.FrameSourceState;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class AbstractC3123e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6514a;

    static {
        int[] iArr = new int[FrameSourceState.values().length];
        try {
            iArr[FrameSourceState.ON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FrameSourceState.STANDBY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f6514a = iArr;
    }
}
