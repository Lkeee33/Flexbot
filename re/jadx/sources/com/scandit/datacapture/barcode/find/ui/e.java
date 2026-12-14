package com.scandit.datacapture.barcode.find.ui;

import com.scandit.datacapture.barcode.internal.module.find.ui.wrappers.t;

/* JADX INFO: loaded from: classes19.dex */
public final class e implements PreviewResolutionRatioHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4005a = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f4006b;

    public final boolean getCloseToFourByThree() {
        float f2 = this.f4005a;
        return f2 != -1.0f && Math.abs(f2 - 1.3333334f) < 0.1f;
    }
}
